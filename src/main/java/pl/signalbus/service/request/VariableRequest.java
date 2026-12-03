package pl.signalbus.service.request;

import pl.signalbus.config.Msg;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.VariableType;

import java.util.UUID;

public record VariableRequest(VariableType type, String name, String description) {

    public VariableRequest {
        if (type == null) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.type.none"));
        }
        name = name == null ? "" : name.strip();
        if ("".equals(description)) {
            description = null;
        }
    }

    public static VariableRequest create(VariableType type,
                                         String name,
                                         String description,
                                         SignalbusProperties.Variable limits) {
        VariableRequest request = new VariableRequest(type, name, description);
        if (request.name().isEmpty() || request.name().length() > limits.maxNameLength()) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.name.length", 1, limits.maxNameLength()));
        }
        if (request.description() != null && request.description().length() > limits.maxDescriptionLength()) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.description.length", limits.maxDescriptionLength()));
        }
        return request;
    }

    public static VariableRequest forDevice(UUID deviceId,
                                            VariableType type,
                                            String name,
                                            String description,
                                            SignalbusProperties.Variable properties) {
        if (deviceId == null) {
            String message = Msg.get("e.i.device.id.none");
            if (type == null) {
                message = Msg.concat(message, Msg.get("e.i.variable.type.none"));
            }
            throw new IllegalArgumentException(message);
        }
        return create(type, name, description, properties);
    }
}
