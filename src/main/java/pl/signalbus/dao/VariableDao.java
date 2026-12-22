package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface VariableDao {

    Table<?> TABLE = table(name("variable"));
    Field<Long> ID = field(name("id"), Long.class);
    Field<String> NAME = field(name("name"), String.class);
    Field<String> DESCRIPTION = field(name("description"), String.class);
    Field<VariableType> TYPE = field(name("type"), VariableType.class);
    Field<VariableDirection> DIRECTION = field(name("direction"), VariableDirection.class);
    Field<UUID> DEVICE_ID = field(name("device_id"), UUID.class);
    Field<Instant> USED_AT = field(name("used_at"), Instant.class);

    List<Variable> findByDeviceId(UUID deviceId);

    Variable insert(UUID deviceId, VariableType type, VariableDirection direction, String name, String description);

    boolean update(long id, VariableType type, VariableDirection direction, String name, String description);

    boolean delete(long id);
}
