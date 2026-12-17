package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;

import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface MagistralaDao {

    Table<?> TABLE = table(name("magistrala"));
    Field<Long> ID = field(name("id"), Long.class);
    Field<String> NAME = field(name("name"), String.class);
    Field<String> DESCRIPTION = field(name("description"), String.class);
    Field<UUID> CONSOLE_ID = field(name("console_id"), UUID.class);

}
