package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.MagistralaVariable;

import java.util.List;
import java.util.UUID;

@Repository
public class MagistralaDaoImpl implements MagistralaDao {
    private final DSLContext dsl;

    public MagistralaDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<Magistrala> findAll(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(record -> new Magistrala(record.value1(), record.value2(), record.value3(), record.value4()));
    }

    public void insert(UUID consoleId, String name, String description) {
        dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
           .values(name, description, consoleId)
           .execute();
    }

    public boolean update(UUID consoleId, long id, String name, String description) {
        return dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    public boolean delete(UUID consoleId, long id) {
        return dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
    }

    public List<MagistralaVariable> findAvailableVariables(UUID consoleId) {
        // TODO: 2026 gru 09   TODO użyj JOOQ
        return dsl.fetch("""
                select v.id, v.name, d.name as device_name, d.id as device_id
                from variable v join device d on d.id = v.device_id
                where d.console_id = ? and not exists
                    (select 1 from magistrala_variable mv where mv.variable_id = v.id)
                order by d.name, v.name, v.id
                """, consoleId).map(r -> new MagistralaVariable(r.get("id", Long.class),
                                                                r.get("name", String.class),
                                                                r.get("device_name", String.class),
                                                                r.get("device_id", UUID.class)));

    }

    public List<MagistralaVariable> findVariables(UUID consoleId, long magistralaId) {
        // TODO użyj JOOQ
        return dsl.fetch("""
                select v.id, v.name, d.name as device_name, d.id as device_id
                from magistrala_variable mv join magistrala m on m.id = mv.magistrala_id
                join variable v on v.id = mv.variable_id join device d on d.id = v.device_id
                where m.console_id = ? and m.id = ? and d.console_id = ?
                order by d.name, v.name, v.id
                """, consoleId, magistralaId, consoleId).map(r -> new MagistralaVariable(r.get("id", Long.class),
                                                                                         r.get("name", String.class),
                                                                                         r.get("device_name", String.class),
                                                                                         r.get("device_id", UUID.class)));

    }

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

    public enum Direction { input, output }

}