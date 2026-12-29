package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.Records;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.Variable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository("MagistralaDaoImpl")
public class MagistralaDaoImpl implements MagistralaDao {

    private final DSLContext dsl;

    public MagistralaDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    public Optional<Magistrala> get(long id) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOptional(Records.mapping(Magistrala::new));
    }

    @Override
    public List<Magistrala> findForConsole(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(Records.mapping(Magistrala::new));
    }

    @Override
    public Magistrala insert(UUID consoleId, String name, String description) {
        return dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
           .values(name, description, consoleId)
           .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID)
           .fetchOne(Records.mapping(Magistrala::new));
    }

    @Override
    public Magistrala update(Magistrala magistrala) {
        return update(magistrala.id(), magistrala.name(), magistrala.description(), magistrala.consoleId());
    }

    @Override
    public Magistrala update(long id, String name, String description, UUID consoleId) {
        return dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .set(CONSOLE_ID, consoleId)
                  .where(ID.eq(id))
                  .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .fetchOne(Records.mapping(Magistrala::new));
    }

    @Override
    public Magistrala delete(long id) {
        return dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .returningResult(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .fetchOne(Records.mapping(Magistrala::new));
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
        return dsl.select(VariableDao.ID,
                          VariableDao.TYPE,
                          VariableDao.DIRECTION,
                          VariableDao.NAME,
                          VariableDao.DESCRIPTION,
                          VariableDao.DEVICE_ID,
                          VariableDao.USED_AT)
                  .from(MagistralaVariableDao.TABLE)
                  .join(VariableDao.TABLE)
                  .on(VariableDao.ID.eq(MagistralaVariableDao.VARIABLE_ID))
                  .join(DeviceDao.TABLE)
                  .on(DeviceDao.ID.eq(VariableDao.DEVICE_ID))
                  .where(MagistralaVariableDao.MAGISTRALA_ID.eq(magistralaId))
                  .orderBy(DeviceDao.NAME, VariableDao.NAME, VariableDao.ID)
                  .fetch(Records.mapping(Variable::new));
    }

    @Override
    public boolean connectVariable(UUID consoleId, long magistralaId, long variableId) {
        // TODO użyj JOOQ
        return dsl.execute("""
                                   insert into magistrala_variable (variable_id, magistrala_id)
                                   select v.id, m.id
                                   from variable v join device d on d.id = v.device_id
                                   join magistrala m on m.console_id = d.console_id
                                   where d.console_id = ? and m.id = ? and v.id = ?
                                   on conflict (variable_id) do nothing
                                   """, consoleId, magistralaId, variableId) == 1;
    }

}