package pl.signalbus.model;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

@Tag("model")
class DeviceRecordTest implements Note {

    @Test
    void todo() {
        todo("Device — testy jednostkowe",
                "Sprawdzić dostęp do pól, opcjonalny opis oraz równość i hashCode rekordów o różnych identyfikatorach i konsolach.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla DeviceRecordTest",
                "Porównać urządzenia różniące się wyłącznie czasem usedAt i sprawdzić, czy zbiór zachowuje oba rekordy.");
    }
}