package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;
import pl.signalbus.model.Console;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

@Repository("ConsoleDaoImpl")
public class ConsoleDaoImpl implements ConsoleDao {

    private final DSLContext dsl;

    public ConsoleDaoImpl(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Override
    public Optional<Console> get(UUID id) {
        return dsl.select(ID, CREATED_AT, LAST_LOGIN)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOptional(org.jooq.Records.mapping(Console::new));
    }
}
