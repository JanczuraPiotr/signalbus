package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Records;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.Variable;

import java.util.List;
import java.util.UUID;


@Repository
public class MagistralaDaoImpl implements MagistralaDao {
    private final DSLContext dsl;

    public MagistralaDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    public List<Magistrala> findAll(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(record -> new Magistrala(record.value1(), record.value2(), record.value3(), record.value4()));
    }

    @Override
    public void insert(UUID consoleId, String name, String description) {
        dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
           .values(name, description, consoleId)
           .execute()
        ;
    }

    @Override
    public boolean update(UUID consoleId, long id, String name, String description) {
        return dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    @Override
    public boolean delete(UUID consoleId, long id) {
        return dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    @Override
    public List<Variable> findAvailableVariables(UUID consoleId) {
        return dsl.select(VariableDao.ID,
                          VariableDao.TYPE,
                          VariableDao.DIRECTION,
                          VariableDao.NAME,
                          VariableDao.DESCRIPTION,
                          VariableDao.DEVICE_ID,
                          VariableDao.USED_AT)
                  .from(VariableDao.TABLE)
                  .where(VariableDao.DEVICE_ID.in(
                          dsl.select(DeviceDao.ID)
                             .from(DeviceDao.TABLE)
                             .where(DeviceDao.CONSOLE_ID.eq(consoleId))))
                  .andNotExists(
                          dsl.selectOne()
                             .from(MagistralaVariableDao.TABLE)
                             .where(MagistralaVariableDao.VARIABLE_ID.eq(VariableDao.ID)))
                  .fetch(Records.mapping(Variable::new));
    }


    @Override
    public List<Variable> findVariables(long magistralaId) {
        return dsl.select(qualified(VariableDao.TABLE, VariableDao.ID),
                          qualified(VariableDao.TABLE, VariableDao.TYPE),
                          qualified(VariableDao.TABLE, VariableDao.DIRECTION),
                          qualified(VariableDao.TABLE, VariableDao.NAME),
                          qualified(VariableDao.TABLE, VariableDao.DESCRIPTION),
                          qualified(VariableDao.TABLE, VariableDao.DEVICE_ID),
                          qualified(VariableDao.TABLE, VariableDao.USED_AT))
                  .from(MagistralaVariableDao.TABLE)
                  .join(MagistralaDao.TABLE)
                    .on(qualified(MagistralaDao.TABLE, MagistralaDao.ID)
                                .eq(qualified(MagistralaVariableDao.TABLE, MagistralaVariableDao.MAGISTRALA_ID)))
                  .join(VariableDao.TABLE)
                    .on(qualified(VariableDao.TABLE, VariableDao.ID)
                                .eq(qualified(MagistralaVariableDao.TABLE, MagistralaVariableDao.VARIABLE_ID)))
                  .join(DeviceDao.TABLE)
                    .on(qualified(DeviceDao.TABLE, DeviceDao.ID)
                                .eq(qualified(VariableDao.TABLE, VariableDao.DEVICE_ID)))
                  .where(qualified(MagistralaDao.TABLE, MagistralaDao.ID)
                                 .eq(magistralaId))
                  .orderBy(qualified(DeviceDao.TABLE, DeviceDao.NAME),
                           qualified(VariableDao.TABLE, VariableDao.NAME),
                           qualified(VariableDao.TABLE, VariableDao.ID))
                  .fetch(Records.mapping(Variable::new));
    }


    private static <T> Field<T> qualified(Table<?> table, Field<T> column) {
        return DSL.field(table.getQualifiedName().append(column.getUnqualifiedName()), column.getDataType());
    }

    @Override
    public boolean connectVariable(UUID consoleId, long magistralaId, long variableId, Direction direction) {
        if (direction == null) {
            return false;
        }
        // TODO użyj JOOQ
        return dsl.execute("""
                                   insert into magistrala_variable (variable_id, magistrala_id, direction)
                                   select v.id, m.id, cast(? as magistrala_direction)
                                   from variable v join device d on d.id = v.device_id
                                   join magistrala m on m.console_id = d.console_id
                                   where d.console_id = ? and m.id = ? and v.id = ?
                                   on conflict (variable_id) do nothing
                                   """, direction.name(), consoleId, magistralaId, variableId) == 1;
    }

    public enum Direction {input, output}

}