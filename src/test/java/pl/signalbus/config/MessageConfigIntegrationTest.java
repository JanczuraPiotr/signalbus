package pl.signalbus.config;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class MessageConfigIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("MessageConfig — testy integracyjne",
                "Sprawdzić w kontekście Springa wspólne rozwiązywanie komunikatów przez MessageSource i szablony Thymeleaf.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MessageConfigIntegrationTest",
                "Rozwiązać ten sam komunikat dla dwóch języków po kolei i sprawdzić, czy drugi wynik używa właściwego języka.");
    }
}
