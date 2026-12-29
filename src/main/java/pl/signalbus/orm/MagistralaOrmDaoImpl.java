package pl.signalbus.orm;

import org.jooq.DSLContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import pl.signalbus.dao.MagistralaDaoImpl;
import pl.signalbus.event.MagistralaDeleteEvent;
import pl.signalbus.event.MagistralaInsertEvent;
import pl.signalbus.event.MagistralaUpdateEvent;
import pl.signalbus.model.Magistrala;

import java.util.UUID;

@Repository
public class MagistralaOrmDaoImpl extends MagistralaDaoImpl {

    private final ApplicationEventPublisher eventPublisher;

    public MagistralaOrmDaoImpl(DSLContext dsl, ApplicationEventPublisher eventPublisher) {
        super(dsl);
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Magistrala insert(UUID consoleId, String name, String description) {
        var record = super.insert(consoleId, name, description);

        if(record != null) {
            eventPublisher.publishEvent(new MagistralaInsertEvent(record));
        }
        return record;
    }

    @Override
    public Magistrala update(long id, String name, String description, UUID consoleId) {
        var record = super.update(id, name, description, consoleId);

        if(record != null) {
            eventPublisher.publishEvent(new MagistralaUpdateEvent(record));
        }
        return record;
    }

    @Override
    public Magistrala delete(long id) {
        var record = super.delete(id);

        if(record != null) {
            eventPublisher.publishEvent(new MagistralaDeleteEvent(record));
        }
        return record;
    }
}