package pl.signalbus.repository;

import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.tools.jdbc.MockConnection;
import org.jooq.tools.jdbc.MockResult;
import org.junit.jupiter.api.Test;
import pl.signalbus.model.Magistrala;
import tool.Note;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MagistralaRepositoryTest implements Note {

    @Test
    void insertIncludesConsoleId() {
        UUID consoleId = UUID.randomUUID();
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("magistrala"), context.sql());
            assertEquals(consoleId, context.bindings()[2]);
            return new MockResult[]{new MockResult(1, null)};
        });
        new MagistralaRepository(DSL.using(connection, SQLDialect.POSTGRES)).insert(consoleId, "bus", null);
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
            assertTrue(context.sql().contains("where \"console_id\" = cast(? as uuid)"), context.sql());
            assertEquals(consoleId, context.bindings()[0]);
            var result = dsl.newResult(id, name, description, console);
            result.add(dsl.newRecord(id, name, description, console).values(1L, "bus", null, consoleId));
            return new MockResult[]{new MockResult(1, result)};
        });
        var repository = new MagistralaRepository(DSL.using(connection, SQLDialect.POSTGRES));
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
        var repository = new MagistralaRepository(DSL.using(connection, SQLDialect.POSTGRES));
        assertFalse(repository.update(consoleId, 1L, "bus", null));
        assertFalse(repository.delete(consoleId, 1L));
    }

    @Test
    void todo() {
        todo("MagistralaRepository — brakujące testy",
                "Sprawdzić udane aktualizowanie i usuwanie, wiele rekordów, kolejność i pustą listę.",
                "Sprawdzić null jako kierunek, mapowanie i sortowanie zmiennych oraz izolację konsol w zapytaniach.");
    }
}