package tool;
import org.jooq.DSLContext;
import org.jooq.Table;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.stream.Collectors;

public final class PostgresTestDatabase {

    @ServiceConnection
    public static final PostgreSQLContainer CONTAINER =
            new PostgreSQLContainer("postgres:17-alpine")
                    .withReuse(true);

    static {
        CONTAINER.start();
    }

    private PostgresTestDatabase() {
    }

    public static void resetDatabase(DSLContext dsl) {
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
}
