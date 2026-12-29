package pl.signalbus.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pl.signalbus.orm.OrmContext;
import tool.Note;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@MockitoBean(types = OrmContext.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StartupConfigLoggerTest implements Note {

    @Autowired
    private StartupConfigLogger startupConfigLogger;

    @Test
    void shouldInitializeWithoutErrors() {
        assertDoesNotThrow(() -> startupConfigLogger.init());
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("StartupConfigLogger — testy integracyjne",
                "Sprawdzić treść logów startowych dla różnych profili i portu przydzielonego przez serwer.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla StartupConfigLoggerTest",
                "Uruchomić aplikację z nadpisanym limitem długości nazwy i sprawdzić wartość w logu startowym.");
    }
}
