package pl.signalbus.service;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class VariableServiceIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("VariableService — testy integracyjne",
                "Przejść od dodania przez aktualizację do usunięcia zmiennej przez usługę i sprawdzić stan PostgreSQL po każdym kroku.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableServiceIntegrationTest",
                "Po nieudanej aktualizacji odczytać zmienną w nowej transakcji i porównać wszystkie pola z pierwotnymi.");
    }
}
