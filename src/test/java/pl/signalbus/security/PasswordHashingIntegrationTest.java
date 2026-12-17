package pl.signalbus.security;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class PasswordHashingIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("PasswordHashing — testy integracyjne",
                "Utworzyć konsolę przez formularz i sprawdzić, czy enkoder używany przez konfigurację logowania weryfikuje zapisany skrót.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla PasswordHashingIntegrationTest",
                "Utworzyć dwie konsole z tym samym hasłem i sprawdzić, czy zapisane skróty są różne.");
    }
}
