package pl.signalbus.dao;

import org.jooq.Field;
import org.jooq.Table;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.MagistralaVariable;
import pl.signalbus.model.Variable;

import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.name;
import static org.jooq.impl.DSL.table;

public interface MagistralaDao {

    Table<?> TABLE = table(name("magistrala"));
    Field<Long> ID = field(name("magistrala", "id"), Long.class);
    Field<String> NAME = field(name("magistrala", "name"), String.class);
    Field<String> DESCRIPTION = field(name("magistrala", "description"), String.class);
    Field<UUID> CONSOLE_ID = field(name("magistrala", "console_id"), UUID.class);

    List<Magistrala> findAll(UUID consoleId);

    void insert(UUID consoleId, String name, String description);

    boolean update(UUID consoleId, long id, String name, String description);

    boolean delete(UUID consoleId, long id);

    List<Variable> findAvailableVariables(UUID consoleId);

    List<Variable> findVariables(long magistralaId);

    boolean connectVariable(UUID consoleId, long magistralaId, long variableId, MagistralaDaoImpl.Direction direction);

}

