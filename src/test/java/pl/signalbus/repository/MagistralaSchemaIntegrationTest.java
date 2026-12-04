package pl.signalbus.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import tool.Note;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
class MagistralaSchemaIntegrationTest implements Note {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void enforcesMembershipDirectionAndCascades() {
        assertEquals(0, jdbc.queryForObject("SELECT count(*) FROM information_schema.columns WHERE table_schema = current_schema() AND table_name = 'magistrala_variable' AND column_name = 'device_id'", Integer.class));
        UUID console = jdbc.queryForObject("INSERT INTO console (password) VALUES ('test') RETURNING id", UUID.class);
        UUID otherConsole = jdbc.queryForObject("INSERT INTO console (password) VALUES ('test') RETURNING id", UUID.class);
        try {
            UUID device = device(console);
            UUID secondDevice = device(console);
            UUID foreignDevice = device(otherConsole);
            long bus = bus(console);
            long secondBus = bus(console);
            long input = variable(device);
            long output = variable(secondDevice);

            membership(bus, device);
            membership(bus, secondDevice);
            assertThrows(DataAccessException.class, () -> membership(bus, foreignDevice));

            connect(bus, input, "input");
            connect(bus, output, "output");
            assertThrows(DataAccessException.class, () -> connect(bus, input, "output"));
            assertThrows(DataAccessException.class, () -> connect(secondBus, variable(device), "input"));
            assertThrows(DataAccessException.class, () -> connect(bus, variable(foreignDevice), "input"));
            assertThrows(DataAccessException.class, () -> connect(bus, variable(device), "invalid"));
            assertThrows(DataAccessException.class, () -> connect(bus, variable(device), null));
            assertThrows(DataAccessException.class, () -> jdbc.update("UPDATE device SET console_id = ? WHERE id = ?", otherConsole, device));
            assertThrows(DataAccessException.class, () -> jdbc.update("UPDATE magistrala SET console_id = ? WHERE id = ?", otherConsole, bus));
            assertThrows(DataAccessException.class, () -> jdbc.update("UPDATE variable SET device_id = ? WHERE id = ?", secondDevice, input));
            assertThrows(DataAccessException.class, () -> membership(secondBus, device));
            assertThrows(DataAccessException.class, () -> jdbc.update("UPDATE magistrala_variable SET magistrala_id = ? WHERE variable_id = ?", secondBus, input));

            jdbc.update("DELETE FROM device WHERE id = ?", device);
            assertEquals(1, jdbc.queryForObject("SELECT count(*) FROM magistrala_variable WHERE magistrala_id = ?", Integer.class, bus));
            jdbc.update("DELETE FROM magistrala WHERE id = ?", bus);
            assertEquals(0, jdbc.queryForObject("SELECT count(*) FROM magistrala_variable WHERE magistrala_id = ?", Integer.class, bus));
        } finally {
            jdbc.update("DELETE FROM console WHERE id IN (?, ?)", console, otherConsole);
        }
        todo("Wygenerowany");
    }

    @Test
    void _20261204171029() {
        todo("pozbądź się jdbc");
    }

    private UUID device(UUID console) {
        return jdbc.queryForObject("INSERT INTO device (name, console_id) VALUES ('device', ?) RETURNING id", UUID.class, console);
    }

    private long bus(UUID console) {
        return jdbc.queryForObject("INSERT INTO magistrala (name, console_id) VALUES ('bus', ?) RETURNING id", Long.class, console);
    }

    private long variable(UUID device) {
        return jdbc.queryForObject("INSERT INTO variable (name, device_id) VALUES ('variable', ?) RETURNING id", Long.class, device);
    }

    private void membership(long bus, UUID device) {
        jdbc.update("UPDATE device SET magistrala_id = ? WHERE id = ?", bus, device);
    }

    private void connect(long bus, long variable, String direction) {
        jdbc.update("INSERT INTO magistrala_variable (magistrala_id, variable_id, direction) VALUES (?, ?, CAST(? AS magistrala_direction))", bus, variable, direction);
    }
}