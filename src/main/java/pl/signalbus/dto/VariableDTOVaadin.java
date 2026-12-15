package pl.signalbus.dto;

import pl.signalbus.model.VariableType;
import pl.signalbus.validator.VariableDTOVaadinValid;

import java.util.UUID;

@VariableDTOVaadinValid
public record VariableDTOVaadin(
        VariableType type,
        String name,
        String description,
        UUID deviceId
) {
}
