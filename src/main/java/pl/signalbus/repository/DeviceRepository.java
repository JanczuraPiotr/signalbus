package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Device;

import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

@Repository
public class DeviceRepository {

    private static final Table<?> DEVICE = table(name("device"));
    private static final Field<UUID> ID = field(name("id"), UUID.class);
    private static final Field<String> NAME = field(name("name"), String.class);
    private static final Field<String> DESCRIPTION = field(name("description"), String.class);
    private static final Field<UUID> CONSOLE_ID = field(name("console_id"), UUID.class);

    private final DSLContext database;

    public DeviceRepository(DSLContext database) {
        this.database = database;
    }

    public List<Device> findAll(UUID consoleId) {
        return database.select(ID, NAME, DESCRIPTION, CONSOLE_ID)
                       .from(DEVICE)
                       .where(CONSOLE_ID.eq(consoleId))
                       .orderBy(NAME, ID)
                       .fetch(record -> new Device(record.value1(), record.value2(), record.value3(), record.value4()));
    }

    public void insert(UUID consoleId, String name, String description) {
        database.insertInto(DEVICE, NAME, DESCRIPTION, CONSOLE_ID)
                .values(name, description, consoleId)
                .execute();
    }

    public boolean update(UUID consoleId, UUID id, String name, String description) {
        return database.update(DEVICE)
                       .set(NAME, name)
                       .set(DESCRIPTION, description)
                       .where(ID.eq(id))
                       .and(CONSOLE_ID.eq(consoleId))
                       .execute() == 1;
    }

    public boolean delete(UUID consoleId, UUID id) {
        return database.deleteFrom(DEVICE)
                       .where(ID.eq(id))
                       .and(CONSOLE_ID.eq(consoleId))
                       .execute() == 1;
    }

}
