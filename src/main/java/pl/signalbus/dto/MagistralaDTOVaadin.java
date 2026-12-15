package pl.signalbus.dto;

import pl.signalbus.validator.MagistralaDTOVaadinValid;

import java.util.UUID;

@MagistralaDTOVaadinValid
public record MagistralaDTOVaadin(
        String name,
        String description,
        UUID consoleId
) {
}
