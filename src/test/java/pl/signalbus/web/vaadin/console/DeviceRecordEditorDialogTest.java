package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Test;
import tool.Note;

class DeviceRecordEditorDialogTest implements Note {

    @Test
    void todo() {
        todo("DeviceEditorDialog — testy jednostkowe",
                "Sprawdzić inicjalizację trybu edycji, odrzucenie białej nazwy i anulowanie bez zapisu.");
    }

    @Test
    void todoSaveNormalizesDeviceFields() {
        todo("DeviceEditorDialog — dane zapisu",
                "Sprawdzić, że dodanie i edycja przekazują identyfikator konsoli, nazwę bez zewnętrznych białych znaków oraz null dla pustego opisu.");
    }

    @Test
    void todoMissingDeviceOnUpdate() {
        todo("DeviceEditorDialog — urządzenie usunięte przed zapisem",
                "Sprawdzić komunikat o brakującym urządzeniu, zamknięcie dialogu i wywołanie odświeżenia, gdy aktualizacja zwraca false.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla DeviceRecordEditorDialogTest",
                "Po błędzie walidacji poprawić nazwę i sprawdzić pojedyncze wywołanie zapisu.");
    }
}
