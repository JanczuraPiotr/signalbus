package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("model")
class VariableTest implements Note {

    @Test
    void todo() {
        todo("Variable — testy jednostkowe",
                "Sprawdzić zachowanie opcjonalnego opisu i równość rekordów różniących się typem lub identyfikatorem urządzenia.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableTest",
                "Sprawdzić, czy zmiana wyłącznie typu z _int8_ na _uint8_ wpływa na równość rekordów.");
    }
}
