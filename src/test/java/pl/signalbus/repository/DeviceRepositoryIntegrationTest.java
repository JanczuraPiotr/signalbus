package pl.signalbus.repository;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import tool.Note;

class DeviceRepositoryIntegrationTest implements Note {

    @Tag("integration")
    @Test
    void todo() {
        todo("DeviceRepository — testy integracyjne",
                "Sprawdzić CRUD w PostgreSQL, kolejność listy i zachowanie przy usuwaniu urządzenia z przypisanymi zmiennymi.");
    }
}
