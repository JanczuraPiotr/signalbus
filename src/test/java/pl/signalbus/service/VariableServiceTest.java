package pl.signalbus.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pattern.DevicePattern;
import pattern.SignalbusPropertiesPattern;
import pattern.VariablePattern;
import pl.signalbus.config.Msg;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.dao.VariableDaoImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class VariableServiceTest {
    static class PROPERTIES extends SignalbusPropertiesPattern { };
    static class DEVICE extends DevicePattern { };
    static class VARIABLE extends VariablePattern { };

    static final int VARIABLE_ID = 1;

    private final VariableDaoImpl dao = mock(VariableDaoImpl.class);
    private VariableServiceImpl service;

    @BeforeEach
    void beforeEach() {
        service = new VariableServiceImpl(dao, PROPERTIES.PROPERTIES);
    }

    @Test
    void respectsConfiguredLimitsForCreateAndUpdate() {
        service.add(DEVICE.ID_DEFAULT, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, VARIABLE.DESCRIPTION);
        service.update(VARIABLE_ID, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MAX, VARIABLE.DESCRIPTION_MAX);

        verify(dao).insert(DevicePattern.ID_DEFAULT, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, VARIABLE.DESCRIPTION);
        verify(dao).update(VARIABLE_ID, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MAX, VARIABLE.DESCRIPTION_MAX);
    }

    @Test
    void normalizesEmptyDescriptionBeforeSaving() {
        when(dao.insert(DEVICE.ID_DEFAULT, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, null))
                .thenReturn(VARIABLE.INT8_RECORD);

        assertEquals(VARIABLE.INT8_RECORD,
                     service.add(DEVICE.ID_DEFAULT, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, ""));
        verify(dao).insert(DEVICE.ID_DEFAULT, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, null);
    }

    @Test
    void preservesAllowedDescriptionCharactersOnUpdate() {
        String description = "a.,\t\n";
        service.update(VARIABLE_ID, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, description);

        verify(dao).update(VARIABLE_ID, VariableType._int8_, VariableDirection.input, VARIABLE.NAME_MIN, description);
    }

    @Test
    void readsStoredNamesLongerThanTheRequestLimit() {
        when(dao.findByDeviceId(DEVICE.ID_DEFAULT)).thenReturn(List.of(VARIABLE.INT8_RECORD));

        assertEquals(List.of(VARIABLE.INT8_RECORD), service.findByDeviceId(DEVICE.ID_DEFAULT));
        verify(dao).findByDeviceId(DEVICE.ID_DEFAULT);
    }

    @Test
    public void create_variable_deviceUnknown() {
        when(dao.insert(DEVICE.ID_UNKNOWN,
                        VariableType._int16_,
                        VariableDirection.input,
                        VARIABLE.NAME_MIN,
                        VARIABLE.DESCRIPTION))
                .thenThrow(new IllegalArgumentException(Msg.get("devcie.e.none", DEVICE.ID_UNKNOWN)));
        assertThrows(IllegalArgumentException.class, () -> service.add(VARIABLE.ID_UNKNOWN,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_MIN,
                                                                       VARIABLE.DESCRIPTION));
        verify(dao).insert(VARIABLE.ID_UNKNOWN, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, VARIABLE.DESCRIPTION);
    }

    @Test
    public void create_variable_invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> service.add(null,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_MIN,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       null, VariableDirection.input,
                                                                       VARIABLE.NAME_MIN,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_NULL,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_BLANK,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_ABOVE_MAX,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_MIN,
                                                                       VARIABLE.DESCRIPTION_ABOVE_MAX));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       "x x",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       "xą",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_, VariableDirection.input,
                                                                       VARIABLE.NAME_MIN,
                                                                       "a$"));
        verifyNoInteractions(dao);

        assertDoesNotThrow(() -> service.add(DevicePattern.ID_DEFAULT,
                                             VariableType._int16_, VariableDirection.input,
                                             VARIABLE.NAME_MIN,
                                             "a b"));
    }


    @Test
    void delegatesUpdateAndDeleteResults() {
        when(dao.update(1, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null)).thenReturn(true);
        when(dao.update(2, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null)).thenReturn(false);
        when(dao.delete(1)).thenReturn(true);
        when(dao.delete(2)).thenReturn(false);

        assertTrue(service.update(1, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null));
        assertFalse(service.update(2, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null));
        assertTrue(service.delete(1));
        assertFalse(service.delete(2));
        verify(dao).update(1, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null);
        verify(dao).update(2, VariableType._int16_, VariableDirection.input, VARIABLE.NAME_MIN, null);
        verify(dao).delete(1);
        verify(dao).delete(2);
    }

    @Test
    void rejectsInvalidUpdatesBeforeAccessingRepository() {
        VariableType variableTypeNull = null;
        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          variableTypeNull, VariableDirection.input,
                                                                          VARIABLE.NAME_MIN,
                                                                          VARIABLE.DESCRIPTION_NULL));
        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          VariableType._int16_, VariableDirection.input,
                                                                          VARIABLE.NAME_BLANK,
                                                                          VARIABLE.DESCRIPTION_NULL));
        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          VariableType._int16_, VariableDirection.input,
                                                                          VARIABLE.NAME_NULL,
                                                                          VARIABLE.DESCRIPTION_NULL));
        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          VariableType._int16_, VariableDirection.input,
                                                                          VARIABLE.NAME_ABOVE_MAX,
                                                                          VARIABLE.DESCRIPTION_NULL));
        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          VariableType._int16_, VariableDirection.input,
                                                                          VARIABLE.NAME_MIN,
                                                                          VARIABLE.DESCRIPTION_ABOVE_MAX));
        verifyNoInteractions(dao);

        assertThrows(IllegalArgumentException.class, () -> service.update(VARIABLE_ID,
                                                                          VariableType._int16_, VariableDirection.input,
                                                                          "x x",
                                                                          VARIABLE.DESCRIPTION_NULL));
    }

    @Test
    void rejectsNullDeviceIdOnRead() {
        assertThrows(IllegalArgumentException.class, () -> service.findByDeviceId(null));
        verifyNoInteractions(dao);
    }

    @Test
    void exposesConfiguredLimits() {
        assertSame(PROPERTIES.VARIABLE, service.limits());
    }

    @Test
    void proponowaneTesty() {
        new tool.Note() {
        }.todo("Propozycja dla VariableServiceTest",
               "Zasymulować wyjątek DAO przy zapisie i sprawdzić, czy usługa nie ponawia zapisu.");
    }
}