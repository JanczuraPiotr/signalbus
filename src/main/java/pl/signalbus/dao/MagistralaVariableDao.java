package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface MagistralaVariableDao {

    Table<?> TABLE = table(name("magistrala_variable"));
    Field<Long> MAGISTRALA_ID = field(name("magistrala_variable", "magistrala_id"), Long.class);
    Field<Long> VARIABLE_ID = field(name("magistrala_variable", "variable_id"), Long.class);


    boolean connectVariable(long magistralaId, long variableId);

}
