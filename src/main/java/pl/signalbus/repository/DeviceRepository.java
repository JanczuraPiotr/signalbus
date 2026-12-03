package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import org.springframework.stereotype.Repository;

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

    private final DSLContext database;

    public DeviceRepository(DSLContext database) {
        this.database = database;
    }

    public List<Device> findAll() {
        return database.select(ID, NAME, DESCRIPTION)
                       .from(DEVICE)
                       .orderBy(NAME, ID)
                       .fetch(record -> new Device(record.value1(), record.value2(), record.value3()));
    }

    public void insert(String name, String description) {
        database.insertInto(DEVICE, NAME, DESCRIPTION)
                .values(name, description)
                .execute();
    }

    public boolean update(UUID id, String name, String description) {
        return database.update(DEVICE)
                       .set(NAME, name)
                       .set(DESCRIPTION, description)
                       .where(ID.eq(id))
                       .execute() == 1;
    }

    public boolean delete(UUID id) {
        return database.deleteFrom(DEVICE)
                       .where(ID.eq(id))
                       .execute() == 1;
    }

    public record Device(UUID id, String name, String description) {
    }
}
