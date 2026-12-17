package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.junit.jupiter.api.Test;
import pl.signalbus.dao.VariableDaoImpl;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.util.UUID;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

class VariableDaoImplDeviceRecordValidationTest implements Note {

    @Test
    void rejectsUnknownDeviceBeforeInserting() {
        var database = mock(DSLContext.class);
        var deviceId = UUID.randomUUID();
        var repository = new VariableDaoImpl(database);

        var exception = assertThrows(IllegalArgumentException.class,
                () -> repository.insert(deviceId, VariableType._int16_, VariableDirection.input, "name", null));

        assertTrue(exception.getMessage().contains(deviceId.toString()));
        verify(database).fetchExists(any(org.jooq.Table.class), any(org.jooq.Condition.class));
        verifyNoMoreInteractions(database);
        todo("Wygenerowany");
    }

    @Test
    void rejectsNullDeviceBeforeAccessingDatabase() {
        var database = mock(DSLContext.class);
        var repository = new VariableDaoImpl(database);

        assertThrows(IllegalArgumentException.class,
                () -> repository.insert(null, VariableType._int16_, VariableDirection.input, "name", null));
        verifyNoMoreInteractions(database);
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("VariableRepository — testy jednostkowe",
                "Sprawdzić mapowanie wiersza z opcjonalnym opisem oraz wynik aktualizacji i usuwania przy braku pasującego identyfikatora.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableDaoImplDeviceRecordValidationTest",
                "Po odrzuceniu nieznanego urządzenia ponowić operację dla istniejącego urządzenia i sprawdzić zapis.");
    }
}