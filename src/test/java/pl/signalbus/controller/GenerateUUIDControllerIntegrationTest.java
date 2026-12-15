package pl.signalbus.controller;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class GenerateUUIDControllerIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("GenerateUUIDController — testy integracyjne",
                "Wywołać /api/v1/console/generate-uuid przez HTTP i sprawdzić status oraz parsowanie treści jako UUID.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla GenerateUUIDControllerIntegrationTest",
                "Wysłać dwa żądania w tej samej sesji i sprawdzić, czy zwracają różne UUID.");
    }
}
