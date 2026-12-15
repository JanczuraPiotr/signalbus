package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class VariableEditorDialogIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("VariableEditorDialog — testy integracyjne",
                "Zapisać zmienną przez dialog dodawania, zmienić jej typ w edycji i sprawdzić odczyt po odświeżeniu strony.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableEditorDialogIntegrationTest",
                "Wyczyścić opis w edytorze i sprawdzić po ponownym odczycie, czy w bazie zapisano null.");
    }
}
