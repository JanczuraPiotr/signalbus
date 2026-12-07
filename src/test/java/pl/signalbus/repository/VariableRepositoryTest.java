package pl.signalbus.repository;

import org.junit.jupiter.api.Test;
import tool.Note;

class VariableRepositoryTest implements Note {


    @Test
    public void update_variable_happyPath() {
        todo("Aktualizacja zmiennej z poprawnymi danymi wejściowymi.");
    }

    @Test
    public void delete_variable_happyPath() {
        todo("Usuwanie zmiennej z poprawnymi danymi wejściowymi.");
    }

    @Test
    void delegatesUpdateAndDeleteResults() {
        todo("Delegowanie wyników aktualizacji i usuwania do repozytorium.");
    }

    @Test
    void todo() {
        todo("VariableRepository — testy integracyjne",
                "Sprawdzić zachowanie klucza obcego po usunięciu urządzenia oraz pusty wynik dla urządzenia bez zmiennych.");
    }
}