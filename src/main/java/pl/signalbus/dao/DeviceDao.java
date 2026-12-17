package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;

import java.time.Instant;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface DeviceDao {

    Table<?> TABLE = table(name("device"));
    Field<UUID> ID = field(name("id"), UUID.class);
    Field<String> NAME = field(name("name"), String.class);
    Field<String> DESCRIPTION = field(name("description"), String.class);
    Field<UUID> CONSOLE_ID = field(name("console_id"), UUID.class);
    Field<Instant> USED_AT = field(name("used_at"), Instant.class);

    void insert(UUID consoleId, String name, String description);

    boolean update(UUID consoleId, UUID id, String name, String description);

    boolean delete(UUID consoleId, UUID id);

}
