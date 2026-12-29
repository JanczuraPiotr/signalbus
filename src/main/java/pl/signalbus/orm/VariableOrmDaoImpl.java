package pl.signalbus.orm;

import org.jooq.DSLContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import pl.signalbus.dao.VariableDaoImpl;
import pl.signalbus.event.VariableDeleteEvent;
import pl.signalbus.event.VariableInsertEvent;
import pl.signalbus.event.VariableUpdateEvent;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.util.UUID;

@Repository
public class VariableOrmDaoImpl extends VariableDaoImpl {

    private final ApplicationEventPublisher eventPublisher;

    public VariableOrmDaoImpl(DSLContext dsl, ApplicationEventPublisher eventPublisher) {
        super(dsl);
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Variable insert(UUID deviceId, VariableType type, VariableDirection direction, String name, String description) {
        var record = super.insert(deviceId,type, direction, name, description);
        if (record != null) {
            eventPublisher.publishEvent(new VariableInsertEvent(record));
        }
        return  record;
    }

    @Override
    public Variable update(long id, VariableType type, VariableDirection direction, String name, String description) {
        var record = super.update(id, type, direction, name, description);
        if(record != null) {
            eventPublisher.publishEvent(new VariableUpdateEvent(record));
        }
        return record;
    }

    @Override
    public Variable delete(long id) {
        var record = super.delete(id);
        if (record != null) {
            eventPublisher.publishEvent(new VariableDeleteEvent(record));
        }
        return record;
    }


}
