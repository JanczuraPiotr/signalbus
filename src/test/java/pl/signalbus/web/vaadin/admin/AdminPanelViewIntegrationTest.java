package pl.signalbus.web.vaadin.admin;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class AdminPanelViewIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("AdminPanelView — testy integracyjne",
                "Sprawdzić wejście uprawnionego administratora do panelu i przekierowanie po wylogowaniu.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla AdminPanelViewIntegrationTest",
                "Po wylogowaniu z panelu odświeżyć jego adres i sprawdzić przekierowanie do logowania.");
    }
}
