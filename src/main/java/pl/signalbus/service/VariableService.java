package pl.signalbus.service;

import org.springframework.stereotype.Service;
import pl.signalbus.config.Msg;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.VariableRecord;
import pl.signalbus.model.VariableType;
import pl.signalbus.dao.VariableDaoImpl;
import pl.signalbus.service.request.VariableRequest;

import java.util.List;
import java.util.UUID;

@Service
public class VariableService {

    private final VariableDaoImpl repository;
    private final SignalbusProperties.Variable properties;

    public VariableService(VariableDaoImpl repository, SignalbusProperties properties) {
        this.repository = repository;
        this.properties = properties.variable();
    }

    public SignalbusProperties.Variable limits() {
        return properties;
    }

    public List<VariableRecord> findByDeviceId(UUID deviceId) {
        if (deviceId == null) {
            throw new IllegalArgumentException(Msg.get("e.i.device.id.none"));
        }
        return repository.findByDeviceId(deviceId);
    }

    public VariableRecord add(UUID deviceId, VariableType type, String name, String description) {
        VariableRequest request = VariableRequest.forDevice(deviceId, type, name, description, properties);
        return repository.insert(deviceId, request.type(), request.name(), request.description());
    }

    public boolean update(long id, VariableType type, String name, String description) {
        VariableRequest request = VariableRequest.create(type, name, description, properties);
        return repository.update(id, request.type(), request.name(), request.description());
    }

    public boolean delete(long id) {
        return repository.delete(id);
    }
}
