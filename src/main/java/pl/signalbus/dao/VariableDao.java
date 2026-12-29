package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface VariableDao {

    Table<?> TABLE = table(name("variable"));
    Field<Long> ID = field(name("variable", "id"), Long.class);
    Field<String> NAME = field(name("variable", "name"), String.class);
    Field<String> DESCRIPTION = field(name("variable", "description"), String.class);
    Field<VariableType> TYPE = field(name("variable", "type"), VariableType.class);
    Field<VariableDirection> DIRECTION = field(name("variable", "direction"), VariableDirection.class);
    Field<UUID> DEVICE_ID = field(name("variable", "device_id"), UUID.class);
    Field<Instant> USED_AT = field(name("variable", "used_at"), Instant.class);

    Optional<Variable> get(long id);

    List<Variable> findByDeviceId(UUID deviceId);

    Variable insert(UUID deviceId, VariableType type, VariableDirection direction, String name, String description);

    Variable update(long id, VariableType type, VariableDirection direction, String name, String description);

    Variable delete(long id);

}
