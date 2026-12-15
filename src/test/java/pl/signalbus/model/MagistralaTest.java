package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("model")
class MagistralaTest implements Note {

    @Test
    void todo() {
        todo("Magistrala — testy jednostkowe",
                "Sprawdzić dostęp do pól, opcjonalny opis oraz równość i hashCode rekordów o różnych identyfikatorach i konsolach.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaTest",
                "Sprawdzić, czy magistrale różniące się tylko consoleId są odrębnymi kluczami mapy.");
    }
}