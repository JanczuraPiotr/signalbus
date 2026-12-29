package pl.signalbus.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import pl.signalbus.config.Msg;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.dao.VariableDao;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.service.request.VariableRequest;

import java.util.List;
import java.util.UUID;

@Service
public class VariableServiceImpl implements  VariableService {
    private static final Logger log = LoggerFactory.getLogger(VariableServiceImpl.class);

    private final VariableDao repository;
    private final SignalbusProperties.Variable properties;

    public VariableServiceImpl(@Qualifier("variableOrmDaoImpl") VariableDao repository, SignalbusProperties properties) {
        this.repository = repository;
        this.properties = properties.variable();
    }


    @Override
    public SignalbusProperties.Variable limits() {
        return properties;
    }

    @Override
    public List<Variable> findByDeviceId(UUID deviceId) {
        log.info("↑ findByDeviceId(UUID {})", deviceId);

        if (deviceId == null) {
            throw new IllegalArgumentException(Msg.get("e.i.device.id.none"));
        }
        var ret = repository.findByDeviceId(deviceId);
        log.info("↓ findByDeviceId(UUID: {}): list<Variable>.size={}", deviceId, ret.size());
        return ret;
    }

    @Override
    public Variable add(UUID deviceId, VariableType type, VariableDirection direction, String name, String description) {
        log.info("↑ add({}, {}, {}, description)", deviceId, type, name);

        VariableRequest request = VariableRequest.forDevice(deviceId, type, direction, name, description, properties);
        var ret = repository.insert(deviceId, request.type(), request.direction(), request.name(), request.description());

        log.info("↓ add({}, {}, {}, description): {}", deviceId, type, name, ret);
        return ret;
    }

    @Override
    public Variable update(long id, VariableType type, VariableDirection direction, String name, String description) {
        log.info("↑ update({}, {}, {}, direction={})", id, type, name, direction);

        VariableRequest request = VariableRequest.create(type, direction, name, description, properties);
        var ret = repository.update(id, request.type(), request.direction(), request.name(), request.description());

        log.info("↓ update({}, {}, {}, description): {}", id, type, name, ret);
        return ret;
    }

    @Override
    public Variable delete(long id) {
        log.info("↑ delete(long: {})", id);

        var ret = repository.delete(id);

        log.info("↓ delete(long: {}): {}", id, ret);
        return ret;
    }
}
