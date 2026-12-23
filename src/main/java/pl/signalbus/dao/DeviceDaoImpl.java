package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.Records;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Device;

import java.util.List;
import java.util.UUID;

@Repository
public class DeviceDaoImpl implements DeviceDao {

    private final DSLContext dsl;

    public DeviceDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<Device> findAll(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(record -> new Device(record.get(ID),
                                              record.get(NAME),
                                              record.get(DESCRIPTION),
                                              record.get(CONSOLE_ID),
                                              record.get(USED_AT))
                  );
    }

    @Override
    public void insert(UUID consoleId, String name, String description) {
        dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
           .values(name, description, consoleId)
           .execute();
    }

    @Override
    public boolean update(UUID consoleId, UUID id, String name, String description) {
        return dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    @Override
    public boolean delete(UUID consoleId, UUID id) {
        return dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    @Override
    public Device device(UUID id) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOne(Records.mapping(Device::new));
    }


}
