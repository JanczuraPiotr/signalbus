package pl.signalbus.web.thymeleaf;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class HomeControllerIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("HomeController — testy integracyjne",
                "Przejść przez przekierowanie do logowania z chronionej trasy i sprawdzić treść formularza dla konsoli i administratora.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla HomeControllerIntegrationTest",
                "Po zalogowaniu i wylogowaniu otworzyć stronę główną i sprawdzić brak danych poprzedniej sesji.");
    }
}
