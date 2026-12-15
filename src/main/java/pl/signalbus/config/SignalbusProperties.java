package pl.signalbus.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "signalbus")
public record SignalbusProperties(
        @DefaultValue Device device,
        @DefaultValue Variable variable
) {

    public record Device (
        @DefaultValue("1") int nameMinLength,
        @DefaultValue("2") int nameMaxLength,
        @DefaultValue("512") int descriptionMaxLength
    ) {
        public Device {
            if (nameMinLength <= 0 || nameMaxLength <= 0 || descriptionMaxLength <= 0) {
                // TODO Msg
                throw new IllegalArgumentException("Device limits must be positive");
            }
            if (nameMinLength > nameMaxLength) {
                // TODO Msg
                throw new IllegalArgumentException("Minimum name length must be less than maximum name length");
            }
        }
    }

    public record Variable(
            @DefaultValue("1") Integer minNameLength,
            @DefaultValue("32") Integer maxNameLength,
            @DefaultValue("512") Integer maxDescriptionLength
    ) {
        public Variable {
            if (minNameLength <= 0 || maxNameLength <= 0 || maxDescriptionLength <= 0) {
                // TODO Msg
                throw new IllegalArgumentException("Variable limits must be positive");
            }
            if (minNameLength > maxNameLength) {
                // TODO Msg
                throw new IllegalArgumentException("Minimum name length must be less than maximum name length");
            }
        }
    }

}