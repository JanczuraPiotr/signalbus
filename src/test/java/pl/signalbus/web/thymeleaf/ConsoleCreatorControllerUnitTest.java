package pl.signalbus.web.thymeleaf;

import org.junit.jupiter.api.Test;
import tool.Note;

class ConsoleCreatorControllerUnitTest implements Note {

    @Test
    void todo() {
        todo("ConsoleCreatorController — testy jednostkowe",
                "Sprawdzić, jakie dane kontroler przekazuje do enkodera i repozytorium oraz co zwraca przy odrzuconym formularzu.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleCreatorControllerUnitTest",
                "Sprawdzić, czy przy niepoprawnym UUID kontroler pomija kodowanie hasła i zapis konsoli.");
    }
}
