package pl.signalbus.controller;

import org.junit.jupiter.api.Test;
import pl.signalbus.service.ConsoleUUIDService;
import pl.signalbus.service.ConsoleUUIDServiceImpl;

import java.util.UUID;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GenerateUUIDControllerTest implements Note {

    @Test
    void shouldGenerateUUID() {
        ConsoleUUIDService service = new ConsoleUUIDServiceImpl();
        GenerateUUIDController controller = new GenerateUUIDController(service);

        String result = controller.generateUUID();

        assertNotNull(result);
        assertDoesNotThrow(() -> UUID.fromString(result));
        todo("Wygenerowany");
    }

    @Test
    void shouldUseConsoleUUIDService() {
        ConsoleUUIDService mockService = () -> "test-uuid-value";
        GenerateUUIDController controller = new GenerateUUIDController(mockService);

        assertEquals("test-uuid-value", controller.generateUUID());
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("GenerateUUIDController — testy jednostkowe",
                "Sprawdzić przekazanie wyniku usługi bez modyfikacji i jednokrotne wywołanie usługi na żądanie.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla GenerateUUIDControllerTest",
                "Zwrócić z atrapy usługi dwa różne UUID i sprawdzić kolejność odpowiedzi kontrolera.");
    }
}
