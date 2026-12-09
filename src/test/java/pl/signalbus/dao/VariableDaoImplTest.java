package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import tool.Note;
import tool.PostgresTestDatabase;
import tool.TestClock;
import tool.TestClockConfig;

@JooqTest
@Testcontainers
@Import({VariableDaoImpl.class, TestClockConfig.class})
class VariableDaoImplTest implements Note {

    @ServiceConnection
    static PostgreSQLContainer postgres = PostgresTestDatabase.CONTAINER;

    @Autowired
    private DSLContext dsl;

    @Autowired
    private TestClock testClock;

    @Autowired
    private VariableDao variableDao;

    @BeforeEach
    void setUp() {
        testClock.reset();
        PostgresTestDatabase.resetDatabase(dsl);
    }

    @Test
    public void update_variable_happyPath() {
        todo("Aktualizacja zmiennej z poprawnymi danymi wejściowymi.");
    }

    @Test
    public void delete_variable_happyPath() {
        todo("Usuwanie zmiennej z poprawnymi danymi wejściowymi.");
    }

    @Test
    void delegatesUpdateAndDeleteResults() {
        todo("Delegowanie wyników aktualizacji i usuwania do repozytorium.");
    }

    @Test
    void todo() {
        todo("VariableRepository — testy integracyjne",
                "Sprawdzić zachowanie klucza obcego po usunięciu urządzenia oraz pusty wynik dla urządzenia bez zmiennych.");
    }
}