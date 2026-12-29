package pl.signalbus;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pl.signalbus.orm.OrmContext;
import tool.Note;

@MockitoBean(types = OrmContext.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SignalbusApplicationTests implements Note {

    @Test
    void todo() {
        todo("SignalbusApplication — testy integracyjne",
                "Uruchomić aplikację z losowym portem i sprawdzić rejestrację tras Vaadin oraz wykonanie migracji na pustej bazie.");
    }
}
