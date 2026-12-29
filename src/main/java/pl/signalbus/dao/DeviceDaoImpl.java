package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.Records;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Device;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository("DeviceDaoImpl")
public class DeviceDaoImpl implements DeviceDao {

    private final DSLContext dsl;

    public DeviceDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    public Optional<Device> get(UUID id) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOptional(Records.mapping(Device::new));
    }

    @Override
    public List<Device> findForConsole(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(Records.mapping(Device::new));
    }

    @Override
    public Device insert(UUID consoleId, String name, String description) {
        return dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
                  .values(name, description, consoleId)
                  .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .fetchOne(Records.mapping(Device::new));
    }

    @Override
    public Device update(UUID id, String name, String description) {
        return dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .fetchOne(Records.mapping(Device::new));
    }

    @Override
    public Device delete(UUID id) {
        return dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .fetchOne(Records.mapping(Device::new));
    }
}
