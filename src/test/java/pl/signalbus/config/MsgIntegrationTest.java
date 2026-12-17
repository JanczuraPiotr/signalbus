package pl.signalbus.config;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class MsgIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("Msg — testy integracyjne",
                "W profilu spoza test sprawdzić wybór Msg i pierwszeństwo pliku z katalogu źródłowego przed zasobem classpath.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MsgIntegrationTest",
                "Zmienić język bieżącego wątku i sprawdzić tłumaczenie tego samego klucza przed zmianą i po niej.");
    }
}
