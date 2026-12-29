package pl.signalbus.service;

import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.util.List;
import java.util.UUID;

public interface VariableService {

    SignalbusProperties.Variable limits();

    List<Variable> findByDeviceId(UUID deviceId);

    Variable add(UUID deviceId, VariableType type, VariableDirection direction, String name, String description);

    Variable update(long id, VariableType type, VariableDirection direction, String name, String description);

    Variable delete(long id);
}
