package pl.signalbus.dao;

import org.jooq.Converter;
import org.jooq.DSLContext;
import org.jooq.DataType;
import org.jooq.Field;
import org.jooq.impl.SQLDataType;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.VariableRecord;
import pl.signalbus.model.VariableType;

import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.val;

@Repository
public class VariableDaoImpl implements VariableDao {

    private static final DataType<VariableType> VARIABLE_TYPE_DATA_TYPE = SQLDataType.VARCHAR.asConvertedDataType(
            Converter.ofNullable(
                    String.class,
                    VariableType.class,
                    VariableType::valueOf,
                    VariableType::name
            )
    );
    private static final Field<VariableType> TYPE = field(name("type"), VARIABLE_TYPE_DATA_TYPE);

    private final DSLContext dsl;

    public VariableDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<VariableRecord> findByDeviceId(UUID deviceId) {
        return dsl.select(ID, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                  .from(TABLE)
                  .where(DEVICE_ID.eq(deviceId))
                  .orderBy(NAME, ID)
                  .fetch(record -> new VariableRecord(
                               record.get(ID),
                               record.get(TYPE),
                               record.get(NAME),
                               record.get(DESCRIPTION),
                               record.get(DEVICE_ID),
                               record.get(USED_AT)
                       ));
    }

    public VariableRecord insert(UUID deviceId, VariableType type, String name, String description) {
        if (deviceId == null || !dsl.fetchExists(DeviceDao.TABLE, DeviceDao.ID.eq(deviceId))) {
            throw new IllegalArgumentException("Device not found: " + deviceId);
        }
        var record = dsl.insertInto(TABLE, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                        .values(enumValue(type), val(name), val(description), val(deviceId))
                        .returning(ID, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                        .fetchOne();

        if (record == null) {
            throw new IllegalStateException("Variable insert returned no row");
        }

        return new VariableRecord(
                record.get(ID),
                record.get(TYPE),
                record.get(NAME),
                record.get(DESCRIPTION),
                record.get(DEVICE_ID),
                record.get(USED_AT)

        );
    }

    public boolean update(long id, VariableType type, String name, String description) {
        return dsl.update(TABLE)
                  .set(TYPE, enumValue(type))
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .execute() > 0;
    }

    public boolean delete(long id) {
        return dsl.deleteFrom(TABLE).where(ID.eq(id)).execute() > 0;
    }

    private static Field<VariableType> enumValue(VariableType type) {
        return field("cast({0} as variable_type)", VARIABLE_TYPE_DATA_TYPE, val(type == null ? null : type.name()));
    }
}
