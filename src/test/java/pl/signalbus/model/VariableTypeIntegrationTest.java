package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("model")
class VariableTypeIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("VariableType — testy integracyjne",
                "Sprawdzić zapis i odczyt każdego typu przez mapowanie jOOQ po migracji schematu PostgreSQL.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableTypeIntegrationTest",
                "Odczytać jednocześnie dwie zmienne typu _int32_ i _uint32_ i sprawdzić rozróżnienie typów.");
    }
}
