package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class ConsoleContainerViewIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("ConsoleContainerView — testy integracyjne",
                "Przejść między trasami konsoli w sesji użytkownika i sprawdzić stan nawigacji i menu po każdej zmianie.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleContainerViewIntegrationTest",
                "Przejść z pulpitu do ustawień i z powrotem, sprawdzając brak duplikatów menu.");
    }
}
