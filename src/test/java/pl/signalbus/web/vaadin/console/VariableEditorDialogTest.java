package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Test;
import tool.Note;

class VariableEditorDialogTest implements Note {

    @Test
    void todo() {
        todo("VariableEditorDialog — testy jednostkowe",
                "Sprawdzić wybór dodania lub aktualizacji i reakcję na błąd walidacji przy zapisie.");
    }

    @Test
    void todoMissingVariableOnUpdate() {
        todo("VariableEditorDialog — zmienna usunięta przed zapisem",
                "Sprawdzić komunikat o brakującej zmiennej, wywołanie odświeżenia i zamknięcie dialogu, gdy aktualizacja zwraca false.");
    }

    @Test
    void todoCancelWithoutSaving() {
        todo("VariableEditorDialog — anulowanie",
                "Sprawdzić, że anulowanie zamyka dialog bez dodania lub aktualizacji zmiennej i bez wywołania odświeżenia.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableEditorDialogTest",
                "Po odrzuceniu nazwy sprawdzić zachowanie typu i opisu w otwartym edytorze.");
    }
}
