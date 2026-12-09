package pl.signalbus.service;

import org.junit.jupiter.api.Test;
import pattern.DevicePattern;
import pattern.Pattern;
import pattern.SignalbusPropertiesPattern;
import pattern.VariablePattern;
import pl.signalbus.model.VariableType;
import pl.signalbus.dao.VariableDaoImpl;
import tool.Note;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class VariableServiceTest implements Note {
    static class PATTERN extends SignalbusPropertiesPattern {};

    private final VariableDaoImpl repository = mock(VariableDaoImpl.class);
    private final VariableService service = new VariableService(repository,
                                                                PATTERN.PROPERTIES.get());

    @Test
    void respectsConfiguredLimitsForCreateAndUpdate() {
        VariableService limited = new VariableService(repository, PATTERN.PROPERTIES_VARIABLE_1_4_5.get());
        limited.add(DevicePattern.ID_DEFAULT, VariableType._int8_, " abcd ", "12345");
        limited.update(1, VariableType._int8_, "abcd", "12345");
        verify(repository).insert(DevicePattern.ID_DEFAULT, VariableType._int8_, "abcd", "12345");
        verify(repository).update(1, VariableType._int8_, "abcd", "12345");
        assertThrows(IllegalArgumentException.class, () -> limited.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int8_,
                                                                       "abcde",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> limited.update(1,
                                                                          VariableType._int8_,
                                                                          "abcd",
                                                                          "123456"));
    }

    @Test
    void normalizesCreateInputBeforeSaving() {
        when(repository.insert(DevicePattern.ID_DEFAULT,
                               VariableType._int8_,
                               VariablePattern.NAME_INT8,
                               VariablePattern.DESCRIPTION_UINT8)
        ).thenReturn(VariablePattern.INT8_RECORD);

        assertEquals(VariablePattern.INT8_RECORD,
                     service.add(DevicePattern.ID_DEFAULT,
                                 VariableType._int8_,
                                 VariablePattern.NAME_INT8,
                                 VariablePattern.DESCRIPTION_UINT8)
        );
    }

    @Test
    void normalizesUpdateInputAndPreservesDescription() {
        String description = " " + "x".repeat(1023);

        service.update(1, VariableType._int8_, "  name  ", description);

        verify(repository).update(1, VariableType._int8_, "name", description);
    }

    @Test
    void readsStoredNamesLongerThanTheRequestLimit() {
        when(repository.findByDeviceId(DevicePattern.ID_DEFAULT)).thenReturn(List.of(VariablePattern.INT8_RECORD));

        assertEquals(List.of(VariablePattern.INT8_RECORD), service.findByDeviceId(DevicePattern.ID_DEFAULT));
    }

    @Test
    void create_variable_happyPath() {
        when(repository.insert(DevicePattern.ID_DEFAULT,
                               VariableType._int8_,
                               VariablePattern.NAME_INT8,
                               VariablePattern.DESCRIPTION_INT8)
        ).thenReturn(VariablePattern.INT8_RECORD);
        when(repository.findByDeviceId(DevicePattern.ID_DEFAULT)).thenReturn(List.of(VariablePattern.INT8_RECORD));
        assertEquals(VariablePattern.INT8_RECORD,
                     service.add(DevicePattern.ID_DEFAULT,
                                 VariableType._int8_,
                                 VariablePattern.NAME_INT8,
                                 VariablePattern.DESCRIPTION_INT8));
        assertEquals(List.of(VariablePattern.INT8_RECORD),
                     service.findByDeviceId(DevicePattern.ID_DEFAULT));
    }

    @Test
    public void create_value_happyPath() {
        todo("Tworzenie zmiennych jako kontynuacja utworzenia definicji zmiennej.",
             "Czy przechowywać wartość ostatniej zmiennej",
             "Czy przechowywać kolejne wartości zgłaszanej zmiennej. Jak długo przechowywać.");
    }

    @Test
    public void create_variable_deviceUnknown() {
        when(repository.insert(VariablePattern.ID_UNKNOWN,
                               VariableType._int16_,
                               VariablePattern.NAME_INT16,
                               VariablePattern.DESCRIPTION_INT16))
                .thenThrow(new IllegalArgumentException("Device not found"));
        assertThrows(IllegalArgumentException.class, () -> service.add(VariablePattern.ID_UNKNOWN,
                                                                       VariableType._int16_,
                                                                       VariablePattern.NAME_INT16,
                                                                       VariablePattern.DESCRIPTION_INT16));
    }

    @Test
    public void create_variable_invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> service.add(null,
                                                                       VariableType._int16_,
                                                                       "name",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       null,
                                                                       "name",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_,
                                                                       null,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_,
                                                                       " ",
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_,
                                                                       Pattern.STR_65,
                                                                       null));
        assertThrows(IllegalArgumentException.class, () -> service.add(DevicePattern.ID_DEFAULT,
                                                                       VariableType._int16_,
                                                                       "name",
                                                                       Pattern.STR_1025));
        verifyNoInteractions(repository);
        todo("Wygenerowany");
    }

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
//        when(repository.delete(1)).thenReturn(true);
//        assertTrue(service.update(1, VariableType._string_, "x".repeat(32), "x".repeat(1024)));
//        assertFalse(service.update(2, VariableType._int16_, "name", null));
//        assertTrue(service.delete(1));
//        assertFalse(service.delete(2));
//        verify(repository).delete(2);
    }

    @Test
    void rejectsInvalidUpdatesBeforeAccessingRepository() {
        assertThrows(IllegalArgumentException.class, () -> service.update(1, null, "name", null));
        assertThrows(IllegalArgumentException.class, () -> service.update(1, VariableType._int16_, null, null));
        assertThrows(IllegalArgumentException.class, () -> service.update(1, VariableType._int16_, " ", null));
        assertThrows(IllegalArgumentException.class, () -> service.update(1, VariableType._int16_, "x".repeat(33), null));
        assertThrows(IllegalArgumentException.class, () -> service.update(1, VariableType._int16_, "name", "x".repeat(1025)));
        verifyNoInteractions(repository);
        todo("Wygenerowany");
    }

    @Test
    void todo() {
        todo("VariableService — testy jednostkowe",
                "Sprawdzić przekazywanie znormalizowanych danych podczas poprawnej aktualizacji oraz wynik dla brakującego rekordu.");
    }
}