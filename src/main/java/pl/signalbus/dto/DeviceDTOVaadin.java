package pl.signalbus.dto;

import pl.signalbus.validator.DeviceDTOVaadinValid;

import java.time.Instant;
import java.util.UUID;

@DeviceDTOVaadinValid
public record DeviceDTOVaadin(
        String name,
        String description,
        UUID consoleId,
        Instant usedAt
) {
}
