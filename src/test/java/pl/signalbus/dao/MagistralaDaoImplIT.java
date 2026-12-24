package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.tools.jdbc.MockConnection;
import org.jooq.tools.jdbc.MockResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.ApplicationEventPublisher;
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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@JooqTest
@Testcontainers
@Import({MagistralaDaoImpl.class, TestClockConfig.class})
class MagistralaDaoImplIT implements Note {

    private final ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);

    @ServiceConnection
    static PostgreSQLContainer postgres = DBMock.DB;

    @Autowired
    private DSLContext dsl;

    @Autowired
    private TestClock testClock;

    @Autowired
    private MagistralaDao magistralaDao;

    @BeforeEach
    void setUp() {
        testClock.reset();
        DBMock.resetDatabasePublic(dsl);
    }

    @Test
    void insertIncludesConsoleId() {
        UUID consoleId = UUID.randomUUID();
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("magistrala"), context.sql());
            assertEquals(consoleId, context.bindings()[2]);
            return new MockResult[]{new MockResult(1, null)};
        });
        new MagistralaDaoImpl(DSL.using(connection, SQLDialect.POSTGRES), publisher).insert(consoleId, "bus", null);
    }

    @Test
    void findAllScopesAndMapsConsoleId() {
        UUID consoleId = UUID.randomUUID();
        var dsl = DSL.using(SQLDialect.POSTGRES);
        var id = DSL.field(DSL.name("id"), Long.class);
        var name = DSL.field(DSL.name("name"), String.class);
        var description = DSL.field(DSL.name("description"), String.class);
        var console = DSL.field(DSL.name("console_id"), UUID.class);
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("where \"magistrala\".\"console_id\" = cast(? as uuid)"), context.sql());
            assertEquals(consoleId, context.bindings()[0]);
            var result = dsl.newResult(id, name, description, console);
            result.add(dsl.newRecord(id, name, description, console).values(1L, "bus", null, consoleId));
            return new MockResult[]{new MockResult(1, result)};
        });
        var repository = new MagistralaDaoImpl(DSL.using(connection, SQLDialect.POSTGRES), publisher);
        assertEquals(List.of(new Magistrala(1L, "bus", null, consoleId)), repository.findAll(consoleId));
    }

    @Test
    void updateAndDeleteAreScopedToConsole() {
        UUID consoleId = UUID.randomUUID();
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("\"console_id\" = cast(? as uuid)"), context.sql());
            assertEquals(consoleId, context.bindings()[context.bindings().length - 1]);
            assertEquals(1L, context.bindings()[context.bindings().length - 2]);
            return new MockResult[]{new MockResult(0, null)};
        });
        var repository = new MagistralaDaoImpl(DSL.using(connection, SQLDialect.POSTGRES), publisher);
        assertFalse(repository.update(consoleId, 1L, "bus", null));
        assertFalse(repository.delete(consoleId, 1L));
    }

    @Test
    void todo() {
        todo("MagistralaRepository — brakujące testy",
                "Sprawdzić udane aktualizowanie i usuwanie, wiele rekordów, kolejność i pustą listę.",
                "Sprawdzić null jako kierunek, mapowanie i sortowanie zmiennych oraz izolację konsol w zapytaniach.");
    }




    @Test
    void enforcesMembershipDirectionAndCascades() {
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
        todo("AI");
    }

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