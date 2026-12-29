package pl.signalbus.orm;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;
import pl.signalbus.dao.ConsoleDaoImpl;

@Repository
public class ConsoleOrmDaoImpl extends ConsoleDaoImpl {

    public ConsoleOrmDaoImpl(DSLContext dsl) {
        super(dsl);
    }

}
