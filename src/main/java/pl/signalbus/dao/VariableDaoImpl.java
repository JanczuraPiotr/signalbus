package pl.signalbus.dao;

import org.jooq.Converter;
import org.jooq.DSLContext;
import org.jooq.DataType;
import org.jooq.Field;
import org.jooq.Records;
import org.jooq.impl.SQLDataType;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import pl.signalbus.config.Msg;
import pl.signalbus.event.VariableDeleteEvent;
import pl.signalbus.event.VariableUpdateEvent;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.util.List;
import java.util.Optional;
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

    private static final Field<VariableDirection> DIRECTION = field(name("direction"),
            SQLDataType.VARCHAR.asConvertedDataType(Converter.ofNullable(
                    String.class, VariableDirection.class, VariableDirection::valueOf, VariableDirection::name)));

    private final DSLContext dsl;
    private final ApplicationEventPublisher eventPublisher;

    public VariableDaoImpl(DSLContext dsl, ApplicationEventPublisher eventPublisher) {
        this.dsl = dsl;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<Variable> get(long id) {
        return dsl.select(ID, TYPE, DIRECTION, NAME, DESCRIPTION, DEVICE_ID, USED_AT)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOptional(Records.mapping(Variable::new));
    }

    @Override
    public List<Variable> findByDeviceId(UUID deviceId) {
        return dsl.select(ID, TYPE, DIRECTION, NAME, DESCRIPTION, DEVICE_ID, USED_AT)
                     .from(TABLE)
                     .where(DEVICE_ID.eq(deviceId))
                     .orderBy(NAME, ID)
                     .fetch(record -> new Variable(
                             record.get(ID),
                             record.get(TYPE),
                             record.get(DIRECTION),
                             record.get(NAME),
                             record.get(DESCRIPTION),
                             record.get(DEVICE_ID),
                             record.get(USED_AT)
                     ))
                ;
    }

    @Override
    public Variable insert(UUID deviceId, VariableType type, VariableDirection direction, String name, String description) {
        if (deviceId == null || !dsl.fetchExists(DeviceDao.TABLE, DeviceDao.ID.eq(deviceId))) {
            throw new IllegalArgumentException(Msg.get("device.e.none", deviceId));
        }
        var record = dsl.insertInto(TABLE, TYPE, DIRECTION, NAME, DESCRIPTION, DEVICE_ID)
                        .values(enumValue(type), directionValue(direction), val(name), val(description), val(deviceId))
                        .returning(ID, TYPE, DIRECTION, NAME, DESCRIPTION, DEVICE_ID, USED_AT)
                        .fetchOne()
                ;

        if (record == null) {
            throw new IllegalStateException(Msg.get("e.db.insert.none"));
        }

        return new Variable(
                record.get(ID),
                record.get(TYPE),
                record.get(DIRECTION),
                record.get(NAME),
                record.get(DESCRIPTION),
                record.get(DEVICE_ID),
                record.get(USED_AT)
        );
    }

    @Override
    public boolean update(long id, VariableType type, VariableDirection direction, String name, String description) {
        var r = dsl.update(TABLE)
                  .set(TYPE, enumValue(type))
                  .set(DIRECTION, directionValue(direction))
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .execute() > 0;
        if(r) {
            eventPublisher.publishEvent(new VariableUpdateEvent(id));
        }
        return r;
    }

    @Override
    public boolean delete(long id) {
        var r = dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .execute() > 0;
        if (r) {
            eventPublisher.publishEvent(new VariableDeleteEvent(id));
        }
        return r;
    }

    private static Field<VariableDirection> directionValue(VariableDirection direction) {
        return field("cast({0} as variable_direction)", DIRECTION.getDataType(), val(direction.name()));
    }

    private static Field<VariableType> enumValue(VariableType type) {
        return field("cast({0} as variable_type)", VARIABLE_TYPE_DATA_TYPE, val(type == null ? null : type.name()));
    }
}
