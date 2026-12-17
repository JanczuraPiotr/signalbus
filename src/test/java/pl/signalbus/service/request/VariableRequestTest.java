package pl.signalbus.service.request;

import org.junit.jupiter.api.Test;
import pattern.SignalbusPropertiesPattern;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import tool.Note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VariableRequestTest implements Note {

    @Test
    void acceptsPermittedCharactersWithoutTrimming() {
        var request = VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                             "A_09",
                                             "a.,\t\n",
                                             SignalbusPropertiesPattern.VARIABLE);

        assertEquals("A_09", request.name());
        assertEquals("a.,\t\n", request.description());
    }

    @Test
    void normalizesEmptyDescriptionToNull() {
        var request = VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                             "xx",
                                             "",
                                             SignalbusPropertiesPattern.VARIABLE);

        assertNull(request.description());
    }

    @Test
    void rejectsNamesAndDescriptionsWithDisallowedCharacters() {
        assertThrows(IllegalArgumentException.class,
                     () -> VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                                  " xx",
                                                  null,
                                                  SignalbusPropertiesPattern.VARIABLE));
        assertThrows(IllegalArgumentException.class,
                     () -> VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                                  "ąx",
                                                  null,
                                                  SignalbusPropertiesPattern.VARIABLE));
        assertThrows(IllegalArgumentException.class,
                     () -> VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                                  "xx",
                                                  "a^b",
                                                  SignalbusPropertiesPattern.VARIABLE));
        assertThrows(IllegalArgumentException.class,
                     () -> VariableRequest.create(VariableType._int8_, VariableDirection.input,
                                                  "xx",
                                                  "a&",
                                                  SignalbusPropertiesPattern.VARIABLE));
    }

    @Test
    void proponowaneTesty() {
        todo("Walidowanie napisów wstawianych jako nazwa i opis zmiennej do przemyślenia");
    }
}
