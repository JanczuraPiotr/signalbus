package pl.signalbus.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "signalbus")
public record SignalbusProperties(
        @DefaultValue Variable variable
) {
    public record Variable(
            @DefaultValue("1") int minNameLength,
            @DefaultValue("32") int maxNameLength,
            @DefaultValue("512") int maxDescriptionLength
    ) {
        public Variable {
            if (minNameLength <= 0 || maxNameLength <= 0 || maxDescriptionLength <= 0) {
                throw new IllegalArgumentException("Variable limits must be positive");
            }
            if (minNameLength > maxNameLength) {
                throw new IllegalArgumentException("Minimum name length must be less than maximum name length");
            }
        }
    }

}