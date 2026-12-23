package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;
import pl.signalbus.model.Device;
import pl.signalbus.orm.DeviceOrm;

import java.time.Instant;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface DeviceDao {

    Table<?> TABLE = table(name("device"));
    Field<UUID> ID = field(name("device", "id"), UUID.class);
    Field<String> NAME = field(name("device", "name"), String.class);
    Field<String> DESCRIPTION = field(name("device", "description"), String.class);
    Field<UUID> CONSOLE_ID = field(name("device", "console_id"), UUID.class);
    Field<Instant> USED_AT = field(name("device", "used_at"), Instant.class);

    void insert(UUID consoleId, String name, String description);

    boolean update(UUID consoleId, UUID id, String name, String description);

    boolean delete(UUID consoleId, UUID id);

    Device device(UUID id);
}
