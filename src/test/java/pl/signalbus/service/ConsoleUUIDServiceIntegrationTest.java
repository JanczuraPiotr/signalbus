package pl.signalbus.service;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class ConsoleUUIDServiceIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("ConsoleUUIDService — testy integracyjne",
                "Sprawdzić wstrzykiwanie usługi do kontrolera API i kreatora oraz format UUID w obu ścieżkach.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleUUIDServiceIntegrationTest",
                "Sprawdzić, czy UUID otrzymany przez API można wykorzystać przy tworzeniu konsoli.");
    }
}
