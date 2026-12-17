package tool;
import org.jooq.DSLContext;
import org.jooq.Table;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class DBMock {

    @ServiceConnection
    public static final PostgreSQLContainer DB =
            new PostgreSQLContainer("postgres:17-alpine")
                    .withReuse(true);

    private static final List<String> EXCLUDED_TABLES = List.of(
            "flyway_schema_history",
            "databasechangelog",
            "databasechangeloglock"
    );
    static {
        DB.start();
    }

    private DBMock() {
    }

    public static void resetTables(DSLContext dsl, Table<?>... tables) {
        if (tables == null || tables.length == 0) {
            return;
        }
        dsl.truncate(tables)
           .restartIdentity()
           .cascade()
           .execute();
    }


    public static void resetDatabasePublic(DSLContext dsl) {
        String tables = dsl.meta().getTables().stream()
                           .filter(table -> "public".equalsIgnoreCase(table.getSchema().getName()))
                           .map(Table::getName)
                           .filter(name -> !name.equalsIgnoreCase("flyway_schema_history")
                                   && !name.equalsIgnoreCase("databasechangelog")
                                   && !name.equalsIgnoreCase("databasechangeloglock"))
                           .map(name -> "\"" + name + "\"")
                           .collect(Collectors.joining(", "));

        if (!tables.isEmpty()) {
            dsl.execute("TRUNCATE TABLE " + tables + " RESTART IDENTITY CASCADE");
        }
    }

    public static void resetDatabaseAll(DSLContext dsl) {
        String excludedListSql = EXCLUDED_TABLES.stream()
                                                .map(name -> "'" + name.toLowerCase() + "'")
                                                .collect(Collectors.joining(", "));

        String resetSql =
                """
                DO $$
                DECLARE
                    tables_to_truncate text;
                    seq RECORD;
                BEGIN
                    -- 1. Znajdź wszystkie tabele we wszystkich schematach poza systemowymi
                    SELECT string_agg(format('%I.%I', schemaname, tablename), ', ')
                    INTO tables_to_truncate
                    FROM pg_tables
                    WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
                      AND schemaname NOT LIKE 'pg_toast%'
                      AND LOWER(tablename) NOT IN (%s);

                    -- 2. Wyczyść tabele i zresetuj powiązane liczniki IDENTITY / SERIAL
                    IF tables_to_truncate IS NOT NULL THEN
                        EXECUTE 'TRUNCATE TABLE ' || tables_to_truncate || ' RESTART IDENTITY CASCADE';
                    END IF;

                    -- 3. Zresetuj WSZYSTKIE sekwencje (również niezależne CREATE SEQUENCE) do ich start_value
                    FOR seq IN
                        SELECT schemaname, sequencename
                        FROM pg_sequences
                        WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
                          AND schemaname NOT LIKE 'pg_toast%'
                    LOOP
                        EXECUTE format('ALTER SEQUENCE %I.%I RESTART', seq.schemaname, seq.sequencename);
                    END LOOP;
                END $$;
                """.formatted(excludedListSql);

        dsl.execute(resetSql);
    }
}
