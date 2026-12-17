package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Test;
import tool.Note;

class VariableDeletionDialogTest implements Note {

    @Test
    void todo() {
        todo("VariableDeletionDialog — testy jednostkowe",
                "Sprawdzić anulowanie bez wywołania usługi i reakcję dialogu na wynik false z usługi.");
    }

    @Test
    void todoConfirmSuccessfulDeletion() {
        todo("VariableDeletionDialog — potwierdzenie usunięcia",
                "Sprawdzić nazwę zmiennej w treści potwierdzenia, przekazanie jej identyfikatora do usługi oraz jednokrotne wywołanie odświeżenia po udanym usunięciu.");
    }

    @Test
    void todoRefreshAfterMissingVariable() {
        todo("VariableDeletionDialog — odświeżenie po nieudanym usunięciu",
                "Sprawdzić, że wynik false wyświetla komunikat o brakującej zmiennej i mimo to jednokrotnie wywołuje odświeżenie.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableDeletionDialogTest",
                "Zasymulować wyjątek usługi i sprawdzić, czy dialog nie zgłasza udanego usunięcia.");
    }
}
