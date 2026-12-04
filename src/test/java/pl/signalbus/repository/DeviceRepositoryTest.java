package pl.signalbus.repository;

import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.tools.jdbc.MockConnection;
import org.jooq.tools.jdbc.MockResult;
import org.junit.jupiter.api.Test;
import pl.signalbus.model.Device;
import tool.Note;

import java.util.UUID;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeviceRepositoryTest implements Note {

    @Test
    void insertIncludesConsoleId() {
        UUID consoleId = UUID.randomUUID();
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("console_id"), context.sql());
            assertEquals(consoleId, context.bindings()[2]);
            return new MockResult[]{new MockResult(1, null)};
        });
        var repository = new DeviceRepository(DSL.using(connection, SQLDialect.POSTGRES));
        repository.insert(consoleId, "device", null);
        todo("AI");
    }

    @Test
    void findAllScopesAndMapsConsoleId() {
        UUID consoleId = UUID.randomUUID();
        UUID deviceId = UUID.randomUUID();
        var dsl = DSL.using(SQLDialect.POSTGRES);
        var id = DSL.field(DSL.name("id"), UUID.class);
        var name = DSL.field(DSL.name("name"), String.class);
        var description = DSL.field(DSL.name("description"), String.class);
        var console = DSL.field(DSL.name("console_id"), UUID.class);
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("where \"console_id\" = cast(? as uuid)"), context.sql());
            assertEquals(consoleId, context.bindings()[0]);
            var result = dsl.newResult(id, name, description, console);
            result.add(dsl.newRecord(id, name, description, console).values(deviceId, "device", null, consoleId));
            return new MockResult[]{new MockResult(1, result)};
        });
        var repository = new DeviceRepository(DSL.using(connection, SQLDialect.POSTGRES));
        assertEquals(List.of(new Device(deviceId, "device", null, consoleId)), repository.findAll(consoleId));
        todo("AI");
    }

    @Test
    void updateAndDeleteAreScopedToConsole() {
        UUID consoleId = UUID.randomUUID();
        UUID deviceId = UUID.randomUUID();
        var connection = new MockConnection(context -> {
            assertTrue(context.sql().contains("\"console_id\" = cast(? as uuid)"), context.sql());
            assertEquals(consoleId, context.bindings()[context.bindings().length - 1]);
            return new MockResult[]{new MockResult(0, null)};
        });
        var repository = new DeviceRepository(DSL.using(connection, SQLDialect.POSTGRES));
        assertTrue(!repository.update(consoleId, deviceId, "device", null));
        assertTrue(!repository.delete(consoleId, deviceId));
        todo("AI");
    }
}
