package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("model")
class MagistralaVariableTest implements Note {

    @Test
    void todo() {
        todo("MagistralaVariable — testy jednostkowe",
                "Sprawdzić równość rekordów i etykietę zawierającą nazwę oraz identyfikator urządzenia i zmiennej, również dla powtarzających się nazw.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaVariableTest",
                "Porównać etykiety dwóch zmiennych o identycznych nazwach urządzeń i zmiennych, lecz różnych UUID urządzeń.");
    }
}