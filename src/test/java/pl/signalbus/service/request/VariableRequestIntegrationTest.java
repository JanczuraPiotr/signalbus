package pl.signalbus.service.request;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class VariableRequestIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("VariableRequest — testy integracyjne",
                "Skonfigurować małe limity w Springu i sprawdzić, czy formularz oraz usługa akceptują te same wartości graniczne.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableRequestIntegrationTest",
                "Przekazać nazwę osiągającą limit dopiero po strip() i sprawdzić wynik walidacji oraz zapisaną wartość.");
    }
}
