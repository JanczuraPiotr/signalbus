package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import pl.signalbus.dao.DeviceDaoImpl;
import pl.signalbus.dao.MagistralaDaoImpl;
import pl.signalbus.dao.MagistralaVariableDaoImpl;
import pl.signalbus.dao.VariableDaoImpl;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.orm.OrmContext;
import tool.DBMock;
import tool.Note;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("integration")
@Tag("repository")
@JooqTest
@Testcontainers
@Import({MagistralaDaoImpl.class, DeviceDaoImpl.class, VariableDaoImpl.class, MagistralaVariableDaoImpl.class})
class MagistralaVariableIntegrationTest implements Note {

    @ServiceConnection
    static PostgreSQLContainer postgres = DBMock.DB;

    @Autowired DSLContext dsl;
    @Qualifier("MagistralaDaoImpl")
    @Autowired
    MagistralaDaoImpl magistralaDao;
    @Qualifier("MagistralaVariableDaoImpl")
    @Autowired
    MagistralaVariableDaoImpl magistralaVariableDao;
    @Qualifier("DeviceDaoImpl")
    @Autowired
    DeviceDaoImpl devices;
    @Qualifier("VariableDaoImpl")
    @Autowired
    VariableDaoImpl variables;

    private UUID createConsole() {
        return dsl.fetchOne("INSERT INTO console (password) VALUES ('test') RETURNING id").get(0, UUID.class);
    }

    @Test
    void onlyFreeVariablesOfTheConsoleCanBeConnected() {
        var console = createConsole();
        var other = createConsole();
        var device = devices.insert(console, "device", null);
        var foreignDevice = devices.insert(other, "foreign", null);
        var variable = variables.insert(device.id(), VariableType.DEFAULT, VariableDirection.input, "local", null);
        var foreign = variables.insert(foreignDevice.id(), VariableType.DEFAULT, VariableDirection.input, "foreign", null);
        long bus = magistralaDao.insert(console, "bus", null).id();
        long foreignBus = magistralaDao.insert(other, "bus", null).id();

        assertEquals(List.of(variable), magistralaDao.findAvailableVariables(console));
        assertFalse(magistralaVariableDao.connectVariable(bus, foreign.id()));
        assertFalse(magistralaVariableDao.connectVariable(foreignBus, variable.id()));
        assertTrue(magistralaVariableDao.connectVariable(bus, variable.id()));
        assertFalse(magistralaVariableDao.connectVariable(bus, variable.id()));
        long secondBus = magistralaDao.insert(console, "second", null).id();
        assertFalse(magistralaVariableDao.connectVariable(secondBus, variable.id()));
        assertTrue(magistralaDao.findAvailableVariables(console).isEmpty());
        assertEquals(List.of(variable), magistralaDao.findVariables(bus));
    }

    @Test
    void _20261204170921() {
        todo("Przypisywanie zmiennych — testy integracyjne",
                "Sprawdzić oba kierunki, brak kierunku oraz nieistniejące identyfikatory i pustą listę.",
                "Sprawdzić mapowanie i sortowanie wielu zmiennych, izolację konsol i ponowną próbę przypisania do innej magistrali.",
                "Sprawdzić jednoczesne próby przypisania tej samej zmiennej oraz usuwanie powiązań przy usuwaniu zmiennej lub magistrali.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaVariableIntegrationTest",
                "Odłączyć zmienną od magistrali i sprawdzić, czy ponownie pojawia się na liście wolnych zmiennych dokładnie raz.");
    }
}