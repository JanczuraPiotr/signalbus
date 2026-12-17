package pl.signalbus.service;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class ConsoleUUIDServiceImplIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("ConsoleUUIDServiceImpl — testy integracyjne",
                "Potwierdzić, że Spring rejestruje implementację i udostępnia ją przez interfejs ConsoleUUIDService.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleUUIDServiceImplIntegrationTest",
                "Wykonać równoległe wywołania tej samej instancji usługi Springa i sprawdzić unikalność UUID.");
    }
}
