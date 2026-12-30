package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository("MagistralaVariableDaoImpl")
public class MagistralaVariableDaoImpl implements MagistralaVariableDao{

    private final DSLContext dsl;

    public MagistralaVariableDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    @Transactional
    public boolean connectVariable(long magistralaId, long variableId) {
        var variable = dsl.select(VariableDao.ID)
                .from(VariableDao.TABLE)
                .join(DeviceDao.TABLE).on(DeviceDao.ID.eq(VariableDao.DEVICE_ID))
                .join(MagistralaDao.TABLE).on(MagistralaDao.CONSOLE_ID.eq(DeviceDao.CONSOLE_ID))
                .where(VariableDao.ID.eq(variableId))
                .and(MagistralaDao.ID.eq(magistralaId))
                .forUpdate().of(VariableDao.TABLE)
                .fetchOne();

        if (variable == null || dsl.fetchExists(TABLE, VARIABLE_ID.eq(variableId))) {
            return false;
        }

        return dsl.insertInto(TABLE)
                .columns(MAGISTRALA_ID, VARIABLE_ID)
                .values(magistralaId, variableId)
                .onConflict(MAGISTRALA_ID, VARIABLE_ID)
                .doNothing()
                .execute() == 1;
    }
}
