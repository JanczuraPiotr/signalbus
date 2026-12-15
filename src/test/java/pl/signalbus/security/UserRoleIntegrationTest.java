package pl.signalbus.security;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class UserRoleIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("UserRole — testy integracyjne",
                "Sprawdzić, czy uprawnienia przypisane podczas logowania odpowiadają rolom wymaganym przez trasy Vaadin.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla UserRoleIntegrationTest",
                "Po wylogowaniu administratora zalogować użytkownika konsoli i sprawdzić brak uprawnień administratora.");
    }
}
