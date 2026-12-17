package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("integration")
@Tag("model")
class VariableIntegrationTest implements Note {

    @Test
    void todo() {
        todo("Variable — testy integracyjne",
                "Zapisać zmienną i odczytać ją przez repozytorium, porównując wszystkie pola rekordu z danymi zapisu.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableIntegrationTest",
                "Po zmianie opisu odczytać zmienną ponownie i sprawdzić zachowanie deviceId i typu.");
    }
}
