package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import pl.signalbus.model.Magistrala;
import tool.Note;
import tool.DBMock;
import tool.TestClock;
import tool.TestClockConfig;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@JooqTest
@Testcontainers
@Import({MagistralaDaoImpl.class, TestClockConfig.class})
class MagistralaDaoImplIT implements Note {

    @ServiceConnection
    static PostgreSQLContainer postgres = DBMock.DB;

    @Autowired
    private DSLContext dsl;

    @Autowired
    private TestClock testClock;

    @Qualifier("MagistralaDaoImpl")
    @Autowired
    private MagistralaDao magistralaDao;

    @BeforeEach
    void setUp() {
        testClock.reset();
        DBMock.resetDatabasePublic(dsl);
    }

    private UUID createConsole() {
        return dsl.fetchOne("INSERT INTO console (password) VALUES ('test') RETURNING id").get(0, UUID.class);
    }

    @Test
    void insertIncludesConsoleId() {
        UUID consoleId = createConsole();
        var bus = magistralaDao.insert(consoleId, "bus", null);

        assertEquals(new Magistrala(bus.id(), "bus", null, consoleId), bus);
        assertEquals(bus, magistralaDao.get(bus.id()).orElseThrow());
    }

    @Test
    void findAllScopesAndMapsConsoleId() {
        UUID consoleId = createConsole();
        var bus = magistralaDao.insert(consoleId, "bus", null);
        magistralaDao.insert(createConsole(), "other", null);

        assertEquals(List.of(bus), magistralaDao.findForConsole(consoleId));
    }

    @Test
    void updateAndDeleteAffectOnlySelectedId() {
        UUID consoleId = createConsole();
        var bus = magistralaDao.insert(consoleId, "bus", null);
        var other = magistralaDao.insert(createConsole(), "other", null);
        var updated = new Magistrala(bus.id(), "updated", null, consoleId);

        assertEquals(updated, magistralaDao.update(bus.id(), "updated", null, consoleId));
        assertEquals(updated, magistralaDao.get(bus.id()).orElseThrow());
        assertEquals(other, magistralaDao.get(other.id()).orElseThrow());
        assertEquals(updated, magistralaDao.delete(bus.id()));
        assertTrue(magistralaDao.get(bus.id()).isEmpty());
        assertEquals(other, magistralaDao.get(other.id()).orElseThrow());
        assertNull(magistralaDao.update(bus.id(), "missing", null, consoleId));
        assertNull(magistralaDao.delete(bus.id()));
    }

    @Test
    void todo() {
        todo("MagistralaRepository — brakujące testy",
                "Sprawdzić udane aktualizowanie i usuwanie, wiele rekordów, kolejność i pustą listę.",
                "Sprawdzić null jako kierunek, mapowanie i sortowanie zmiennych oraz izolację konsol w zapytaniach.");
    }


//    @Test
//    void enforcesMembershipDirectionAndCascades() {
//        assertEquals(0, dsl.fetchOne("SELECT count(*) FROM information_schema.columns WHERE table_schema = current_schema() AND table_name = 'magistrala_variable' AND column_name = 'device_id'").get(0, Integer.class));
//        UUID console = dsl.fetchOne("INSERT INTO console (password) VALUES ('test') RETURNING id").get(0, UUID.class);
//        UUID otherConsole = dsl.fetchOne("INSERT INTO console (password) VALUES ('test') RETURNING id").get(0, UUID.class);
//        try {
//            UUID device = device(console);
//            UUID secondDevice = device(console);
//            UUID foreignDevice = device(otherConsole);
//            long bus = bus(console);
//            long secondBus = bus(console);
//            long input = variable(device);
//            long output = variable(secondDevice);
//
//            membership(bus, device);
//            membership(bus, secondDevice);
//            assertThrows(DataAccessException.class, () -> membership(bus, foreignDevice));
//
//            connect(bus, input, "input");
//            connect(bus, output, "output");
//            assertThrows(DataAccessException.class, () -> connect(bus, input, "output"));
//            assertThrows(DataAccessException.class, () -> connect(secondBus, variable(device), "input"));
//            assertThrows(DataAccessException.class, () -> connect(bus, variable(foreignDevice), "input"));
//            assertThrows(DataAccessException.class, () -> connect(bus, variable(device), "invalid"));
//            assertThrows(DataAccessException.class, () -> connect(bus, variable(device), null));
//            assertThrows(DataAccessException.class, () -> dsl.execute("UPDATE device SET console_id = ? WHERE id = ?", otherConsole, device));
//            assertThrows(DataAccessException.class, () -> dsl.execute("UPDATE magistrala SET console_id = ? WHERE id = ?", otherConsole, bus));
//            assertThrows(DataAccessException.class, () -> dsl.execute("UPDATE variable SET device_id = ? WHERE id = ?", secondDevice, input));
//            assertThrows(DataAccessException.class, () -> membership(secondBus, device));
//            assertThrows(DataAccessException.class, () -> dsl.execute("UPDATE magistrala_variable SET magistrala_id = ? WHERE variable_id = ?", secondBus, input));
//
//            dsl.execute("DELETE FROM device WHERE id = ?", device);
//            assertEquals(1, dsl.fetchOne("SELECT count(*) FROM magistrala_variable WHERE magistrala_id = ?", bus).get(0, Integer.class));
//            dsl.execute("DELETE FROM magistrala WHERE id = ?", bus);
//            assertEquals(0, dsl.fetchOne("SELECT count(*) FROM magistrala_variable WHERE magistrala_id = ?", bus).get(0, Integer.class));
//        } finally {
//            dsl.execute("DELETE FROM console WHERE id IN (?, ?)", console, otherConsole);
//        }
//        todo("AI");
//    }

//    private UUID device(UUID console) {
//        return dsl.fetchOne("INSERT INTO device (name, console_id) VALUES ('device', ?) RETURNING id", console).get(0, UUID.class);
//    }
//
//    private long bus(UUID console) {
//        return dsl.fetchOne("INSERT INTO magistrala (name, console_id) VALUES ('bus', ?) RETURNING id", console).get(0, Long.class);
//    }
//
//    private long variable(UUID device) {
//        return dsl.fetchOne("INSERT INTO variable (name, device_id, direction) VALUES ('variable', ?, 'input') RETURNING id", device).get(0, Long.class);
//    }
//
//    private void membership(long bus, UUID device) {
//        dsl.execute("UPDATE device SET magistrala_id = ? WHERE id = ?", bus, device);
//    }
//
//    private void connect(long bus, long variable, String direction) {
//        dsl.execute("INSERT INTO magistrala_variable (magistrala_id, variable_id, direction) VALUES (?, ?, CAST(? AS magistrala_direction))", bus, variable, direction);
//    }

}