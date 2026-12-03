package pl.signalbus.repository;

import org.flywaydb.core.Flyway;
import org.jooq.SQLDialect;
import org.junit.jupiter.api.Test;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableType;
import tool.Note;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import static org.jooq.impl.DSL.using;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VariableRepositoryTest implements Note {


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
    void migratesExistingEnumValues() throws SQLException {
        fail("Popraw po zmianach");
        String url = "jdbc:tc:postgresql:17-alpine:///signalbus";
        try (var connection = DriverManager.getConnection(url, "test", "test")) {
            Flyway.configure().dataSource(url, "test", "test").target("3").load().migrate();
            var db = using(connection, SQLDialect.POSTGRES);
            var device = UUID.randomUUID();
            db.execute("insert into device (id, name) values (?, ?)", device, "device");
            db.execute("insert into variable (type, name, device_id) values ('_bit8_', 'legacy', ?)", device);

            Flyway.configure().dataSource(url, "test", "test").load().migrate();
            assertEquals(VariableType._int8_, new VariableRepository(db).findByDeviceId(device).getFirst().type());
        }
        todo("Wygenerowany");
    }

    @Test
    void updatesAndDeletesPersistedVariables() throws SQLException {
        fail("Popraw po zmianach");
        String url = "jdbc:tc:postgresql:17-alpine:///signalbus";
        try (var connection = DriverManager.getConnection(url, "test", "test")) {
            Flyway.configure().dataSource(url, "test", "test").load().migrate();
            var db = using(connection, SQLDialect.POSTGRES);
            var device = UUID.randomUUID();
            db.execute("insert into device (id, name) values (?, ?)", device, "device");
            var repository = new VariableRepository(db);
            var _8Bit = repository.insert(device, VariableType._int8_, "zmienna 8 bit", "description");
            var _16Bit = repository.insert(device, VariableType._int16_, "zmienna 16 bit", null);
            assertTrue(repository.update(_8Bit.id(), VariableType._uint32_, "updated", null));
            assertEquals(List.of(new Variable(_8Bit.id(), VariableType._uint32_, "updated", null, device), _16Bit),
                         new VariableRepository(db).findByDeviceId(device));
            assertFalse(repository.update(-1, VariableType._int16_, "missing", null));
            assertTrue(repository.delete(_8Bit.id()));
            assertFalse(repository.delete(_8Bit.id()));
            assertEquals(List.of(_16Bit), new VariableRepository(db).findByDeviceId(device));
        }
        todo("Wygenerowany");
    }

    @Test
    void persistsEnumValuesAndScopesResultsToDevice() throws SQLException {
        fail("Popraw po zmianach");
        String url = "jdbc:tc:postgresql:17-alpine:///signalbus";
        try (var connection = DriverManager.getConnection(url, "test", "test")) {
            Flyway.configure().dataSource(url, "test", "test").load().migrate();
            var db = using(connection, SQLDialect.POSTGRES);
            var first = UUID.randomUUID();
            var second = UUID.randomUUID();
            db.execute("insert into device (id, name) values (?, ?), (?, ?)", first, "first", second, "second");
            var repository = new VariableRepository(db);
            var byteVariable = repository.insert(first, VariableType._int8_, "a", null);
            var intVariable = repository.insert(first, VariableType._int16_, "b", "description");
            var otherVariable = repository.insert(second, VariableType._bit_, "c", null);
            assertTrue(byteVariable.id() > 0);
            assertNotEquals(byteVariable.id(), intVariable.id());
            assertEquals(first, byteVariable.deviceId());
            assertEquals("description", intVariable.description());
            assertEquals(List.of(byteVariable, intVariable), repository.findByDeviceId(first));
            assertEquals(List.of(otherVariable), repository.findByDeviceId(second));
            assertThrows(IllegalArgumentException.class, () -> repository.insert(UUID.randomUUID(), VariableType._int16_, "missing", null));
            db.execute("delete from device where id = ?", first);
            assertTrue(repository.findByDeviceId(first).isEmpty());
            assertEquals(List.of(otherVariable), repository.findByDeviceId(second));

            for (var type : VariableType.values()) {
                var variable = repository.insert(second, type, type.name(), null);
                assertEquals(type, variable.type());
            }
            assertEquals(VariableType.values().length + 1, repository.findByDeviceId(second).size());
        }
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("VariableRepository — testy integracyjne",
                "Sprawdzić zachowanie klucza obcego po usunięciu urządzenia oraz pusty wynik dla urządzenia bez zmiennych.");
    }
}