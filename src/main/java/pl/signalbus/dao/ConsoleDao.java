package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;

import java.security.Timestamp;
import java.util.UUID;

import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface ConsoleDao {
    Table<?> TABLE = table(name("console"));
    Field<UUID> ID = TABLE.field(name("id"), UUID.class);
    Field<Timestamp> CREATED_AT = TABLE.field(name("created_at"), Timestamp.class);
    Field<Timestamp> LAST_LOGIN = TABLE.field(name("last_login"), Timestamp.class);
}
