package pl.signalbus;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import tool.Note;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SignalbusApplicationTests implements Note {

    @Test
    void todo() {
        todo("SignalbusApplication — testy integracyjne",
                "Uruchomić aplikację z losowym portem i sprawdzić rejestrację tras Vaadin oraz wykonanie migracji na pustej bazie.");
    }
}
