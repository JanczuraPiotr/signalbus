package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;
import pl.signalbus.model.Console;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface ConsoleDao {
    Table<?> TABLE = table(name("console"));
    Field<UUID> ID = field(name("console", "id"), UUID.class);
    Field<Instant> CREATED_AT = field(name("console", "created_at"), Instant.class);
    Field<Instant> LAST_LOGIN = field(name("console", "last_login"), Instant.class);

    Optional<Console> get(UUID id);
}
