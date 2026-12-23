package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Test;
import tool.Note;

class MagistralaVariableDialogTest implements Note {

    @Test
    void _20261223140115() {
        todo("Wybór zmiennej na magistrali musi być powiązany z nazwą urządzenia");
    }

    @Test
    void todo() {
        todo("MagistralaVariableDialog — testy jednostkowe i integracyjne",
                "Sprawdzić brak zmiennej lub kierunku osobno, pustą listę, anulowanie, etykiety i oba kierunki.",
                "Sprawdzić odświeżenie listy po konflikcie i pełny przepływ z zapisem i ponownym otwarciem widoku; podstawowe ścieżki są w MagistralaViewTest.");
    }

    @Test
    void todoConflictKeepsDialogOpen() {
        todo("MagistralaVariableDialog — stan po konflikcie",
                "Sprawdzić, że nieudane połączenie wyświetla komunikat, czyści wybraną zmienną, pozostawia dialog otwarty i wywołuje odświeżenie widoku.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaVariableDialogTest",
                "Po odświeżeniu listy wolnych zmiennych sprawdzić wyczyszczenie wyboru niedostępnej już zmiennej.");
    }
}