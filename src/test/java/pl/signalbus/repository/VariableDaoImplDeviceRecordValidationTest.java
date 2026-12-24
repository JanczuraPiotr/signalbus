package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;
import pattern.DevicePattern;
import pattern.VariablePattern;
import pl.signalbus.dao.VariableDaoImpl;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

class VariableDaoImplDeviceRecordValidationTest implements Note {

    private final ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);

    @Test
    void rejectsUnknownDeviceBeforeInserting() {
        var database = mock(DSLContext.class);
        var repository = new VariableDaoImpl(database, publisher);

        var exception = assertThrows(IllegalArgumentException.class,
                () -> repository.insert(DevicePattern.ID_UNKNOWN,
                                        VariableType._int16_,
                                        VariableDirection.input,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX));

        assertTrue(exception.getMessage().contains(DevicePattern.ID_UNKNOWN.toString()));
        verify(database).fetchExists(any(org.jooq.Table.class), any(org.jooq.Condition.class));
        verifyNoMoreInteractions(database);
    }

    @Test
    void rejectsNullDeviceBeforeAccessingDatabase() {
        var database = mock(DSLContext.class);
        var repository = new VariableDaoImpl(database, publisher);

        assertThrows(IllegalArgumentException.class,
                () -> repository.insert(DevicePattern.ID_NULL,
                                        VariableType._int16_,
                                        VariableDirection.input,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_MIN));
        verifyNoMoreInteractions(database);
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