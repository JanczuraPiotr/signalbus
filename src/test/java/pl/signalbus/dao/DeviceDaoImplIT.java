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
@Import({DeviceDaoImpl.class, TestClockConfig.class})
class DeviceDaoImplIT implements Note {

    @ServiceConnection
    static PostgreSQLContainer postgres = PostgresTestDatabase.CONTAINER;

    @Autowired
    private DSLContext dsl;

    @Autowired
    private TestClock testClock;

    @Autowired
    private DeviceDao deviceDao;

    @BeforeEach
    void setUp() {
        testClock.reset();
        PostgresTestDatabase.resetDatabase(dsl);
    }

    @Test
    void todo() {
        todo("DeviceDaoImpl — testy automatyczne",
                "Sprawdzić dodawanie urządzenia, mapowanie wszystkich pól oraz filtrowanie i sortowanie listy po nazwie i identyfikatorze.",
                "Sprawdzić aktualizację i usuwanie istniejącego urządzenia oraz wynik dla nieistniejącego identyfikatora lub innej konsoli.");
    }
}
