package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Test;
import tool.Note;

class VariableFormTest implements Note {

    @Test
    void todo() {
        todo("VariableForm — testy jednostkowe",
                "Sprawdzić domyślny typ, wypełnienie pól w edycji przy opisie null i zastosowanie limitów długości.");
    }

    @Test
    void todoRequiredFieldsValidation() {
        todo("VariableForm — walidacja wymaganych pól",
                "Sprawdzić, że pusta lub biała nazwa oraz brak typu powodują pusty wynik walidacji i błędy odpowiednich pól.");
    }

    @Test
    void todoValidatedRequestBoundaries() {
        todo("VariableForm — granice danych żądania",
                "Sprawdzić nazwę i opis na granicy skonfigurowanych limitów oraz ponad nimi, a dla poprawnych danych wartości utworzonego VariableRequest.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableFormTest",
                "Wczytać kolejno dwie zmienne i sprawdzić, czy null w drugim opisie usuwa poprzedni tekst.");
    }
}
