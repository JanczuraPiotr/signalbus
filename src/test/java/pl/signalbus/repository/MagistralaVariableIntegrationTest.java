package pl.signalbus.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import tool.Note;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class MagistralaVariableIntegrationTest implements Note {
    @Autowired JdbcTemplate jdbc;
    @Autowired MagistralaRepository repository;

    @Test
    void onlyFreeVariablesOfTheConsoleCanBeConnected() {
        UUID console = jdbc.queryForObject("insert into console (password) values ('test') returning id", UUID.class);
        UUID other = jdbc.queryForObject("insert into console (password) values ('test') returning id", UUID.class);
        try {
            UUID device = jdbc.queryForObject("insert into device (name, console_id) values ('device', ?) returning id", UUID.class, console);
            UUID foreignDevice = jdbc.queryForObject("insert into device (name, console_id) values ('foreign', ?) returning id", UUID.class, other);
            long variable = jdbc.queryForObject("insert into variable (name, device_id) values ('v', ?) returning id", Long.class, device);
            long foreign = jdbc.queryForObject("insert into variable (name, device_id) values ('v', ?) returning id", Long.class, foreignDevice);
            long bus = jdbc.queryForObject("insert into magistrala (name, console_id) values ('bus', ?) returning id", Long.class, console);
            long foreignBus = jdbc.queryForObject("insert into magistrala (name, console_id) values ('bus', ?) returning id", Long.class, other);
            assertEquals(1, repository.findAvailableVariables(console).size());
            assertFalse(repository.connectVariable(console, bus, foreign, MagistralaRepository.Direction.input));
            assertFalse(repository.connectVariable(console, foreignBus, variable, MagistralaRepository.Direction.input));
            assertTrue(repository.connectVariable(console, bus, variable, MagistralaRepository.Direction.output));
            assertFalse(repository.connectVariable(console, bus, variable, MagistralaRepository.Direction.input));
            assertTrue(repository.findAvailableVariables(console).isEmpty());
            assertEquals(variable, repository.findVariables(console, bus).getFirst().id());
            assertEquals("output", jdbc.queryForObject("select direction::text from magistrala_variable where variable_id = ?", String.class, variable));
        } finally {
            jdbc.update("delete from console where id in (?, ?)", console, other);
        }
    }


    @Test
    void _20261204170936() {
        todo("pozbądź się jdbc");
    }

    @Test
    void _20261204170921() {
        todo("Przypisywanie zmiennych — testy integracyjne",
                "Sprawdzić oba kierunki, brak kierunku oraz nieistniejące identyfikatory i pustą listę.",
                "Sprawdzić mapowanie i sortowanie wielu zmiennych, izolację konsol i ponowną próbę przypisania do innej magistrali.",
                "Sprawdzić jednoczesne próby przypisania tej samej zmiennej oraz usuwanie powiązań przy usuwaniu zmiennej lub magistrali.");
    }
}