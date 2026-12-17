package pl.signalbus.service.request;

import pl.signalbus.config.Msg;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.validator.FieldCharacterRules;

import java.util.UUID;

public record VariableRequest(VariableType type, VariableDirection direction, String name, String description) {

    public VariableRequest {
        if (type == null) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.type.none"));
        }
        if (direction == null) {
            throw new IllegalArgumentException(Msg.get("console.variable.direction.required"));
        }
        name = name == null ? "" : name;
        if ("".equals(description)) {
            description = null;
        }
    }

    public static VariableRequest create(VariableType type,
                                         VariableDirection direction,
                                         String name,
                                         String description,
                                         SignalbusProperties.Variable limits) {
        VariableRequest request = new VariableRequest(type, direction, name, description);
        if (request.name().isEmpty() || request.name().length() > limits.maxNameLength()) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.name.length", 1, limits.maxNameLength()));
        }
        if (!FieldCharacterRules.hasValidNameCharacters(request.name())) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.name.characters"));
        }
        if (request.description() != null && request.description().length() > limits.maxDescriptionLength()) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.description.length", limits.maxDescriptionLength()));
        }
        if (!FieldCharacterRules.hasValidDescriptionCharacters(request.description())) {
            throw new IllegalArgumentException(Msg.get("e.i.variable.description.characters"));
        }
        return request;
    }

    public static VariableRequest forDevice(UUID deviceId,
                                            VariableType type,
                                            VariableDirection direction,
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
        return create(type, direction, name, description, properties);
    }
}
