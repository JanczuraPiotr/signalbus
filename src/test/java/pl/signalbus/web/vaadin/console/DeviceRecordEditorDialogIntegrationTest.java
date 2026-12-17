package pl.signalbus.web.vaadin.console;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class DeviceRecordEditorDialogIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("DeviceEditorDialog — testy integracyjne",
                "Dodać i edytować urządzenie przez dialog, a następnie sprawdzić zapis nazwy i opisu po przeładowaniu widoku.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla DeviceRecordEditorDialogIntegrationTest",
                "Anulować edycję urządzenia, ponownie otworzyć dialog i porównać pola z danymi w bazie.");
    }
}
