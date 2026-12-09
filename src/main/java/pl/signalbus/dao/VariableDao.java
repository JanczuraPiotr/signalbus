package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;

import java.time.Instant;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface VariableDao {

    Table<?> TABLE = table(name("variable"));
    Field<Long> ID = field(name("id"), Long.class);
    Field<String> NAME = field(name("name"), String.class);
    Field<String> DESCRIPTION = field(name("description"), String.class);
    Field<UUID> DEVICE_ID = field(name("device_id"), UUID.class);
    Field<Instant> USED_AT = field(name("used_at"), Instant.class);
}
