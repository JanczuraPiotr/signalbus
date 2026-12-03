package pl.signalbus.repository;

import org.jooq.Converter;
import org.jooq.DSLContext;
import org.jooq.DataType;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.SQLDataType;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableType;

import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;
import static org.jooq.impl.DSL.val;

@Repository
public class VariableRepository {

    private static final Table<?> VARIABLE = table(name("variable"));
    private static final Table<?> DEVICE = table(name("device"));
    private static final Field<UUID> DEVICE_TABLE_ID = field(name("id"), UUID.class);
    private static final Field<Long> ID = field(name("id"), Long.class);
    private static final Field<String> NAME = field(name("name"), String.class);
    private static final Field<String> DESCRIPTION = field(name("description"), String.class);
    private static final Field<UUID> DEVICE_ID = field(name("device_id"), UUID.class);

    private static final DataType<VariableType> VARIABLE_TYPE_DATA_TYPE = SQLDataType.VARCHAR.asConvertedDataType(
            Converter.ofNullable(
                    String.class,
                    VariableType.class,
                    VariableType::valueOf,
                    VariableType::name
            )
    );
    private static final Field<VariableType> TYPE = field(name("type"), VARIABLE_TYPE_DATA_TYPE);

    private final DSLContext database;

    public VariableRepository(DSLContext database) {
        this.database = database;
    }

    public List<Variable> findByDeviceId(UUID deviceId) {
        return database.select(ID, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                       .from(VARIABLE)
                       .where(DEVICE_ID.eq(deviceId))
                       .orderBy(NAME, ID)
                       .fetch(record -> new Variable(
                               record.value1(),
                               record.value2(),
                               record.value3(),
                               record.value4(),
                               record.value5()
                       ));
    }

    public Variable insert(UUID deviceId, VariableType type, String name, String description) {
        if (deviceId == null || !database.fetchExists(DEVICE, DEVICE_TABLE_ID.eq(deviceId))) {
            throw new IllegalArgumentException("Device not found: " + deviceId);
        }
        var record = database.insertInto(VARIABLE, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                             .values(enumValue(type), val(name), val(description), val(deviceId))
                             .returning(ID, TYPE, NAME, DESCRIPTION, DEVICE_ID)
                             .fetchOne();

        if (record == null) {
            throw new IllegalStateException("Variable insert returned no row");
        }

        return new Variable(
                record.get(ID),
                record.get(TYPE),
                record.get(NAME),
                record.get(DESCRIPTION),
                record.get(DEVICE_ID)
        );
    }

    public boolean update(long id, VariableType type, String name, String description) {
        return database.update(VARIABLE)
                       .set(TYPE, enumValue(type))
                       .set(NAME, name)
                       .set(DESCRIPTION, description)
                       .where(ID.eq(id))
                       .execute() > 0;
    }

    public boolean delete(long id) {
        return database.deleteFrom(VARIABLE).where(ID.eq(id)).execute() > 0;
    }

    private static Field<VariableType> enumValue(VariableType type) {
        return field("cast({0} as variable_type)", VARIABLE_TYPE_DATA_TYPE, val(type == null ? null : type.name()));
    }
}
