package pl.signalbus.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;
import pattern.SignalbusPropertiesPattern;

import java.util.Map;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SignalbusPropertiesTest implements Note {
    static class PATTERN extends SignalbusPropertiesPattern {}
    @EnableConfigurationProperties(SignalbusProperties.class)
    static class TestConfiguration {}

    @Test
    void loadsConfiguredValues() {
        try (var context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", Map.of(
                    "signalbus.variable.max-name-length", "4",
                    "signalbus.variable.max-description-length", "5")));
            context.register(TestConfiguration.class);
            context.refresh();
            assertEquals(PATTERN.PROPERTIES_VARIABLE_1_4_5.get(),
                    context.getBean(SignalbusProperties.class));
        }
        todo("Wygenerowany");
    }

    @Test
    void rejectsNonPositiveLimits() {
        assertThrows(IllegalArgumentException.class, PATTERN.VARIABLE_0_5_10::get);
        assertThrows(IllegalArgumentException.class, PATTERN.VARIABLE_4_0_10::get);
        assertThrows(IllegalArgumentException.class, PATTERN.VARIABLE_4_5_0::get);
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("SignalbusProperties — testy integracyjne",
                "Sprawdzić nadpisanie pojedynczego limitu z konfiguracji profilu i zachowanie pozostałych wartości.");
    }
}
