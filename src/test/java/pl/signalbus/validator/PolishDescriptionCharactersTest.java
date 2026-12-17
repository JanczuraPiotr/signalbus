package pl.signalbus.validator;

import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.dto.DeviceDTOVaadin;
import pl.signalbus.dto.MagistralaDTOVaadin;
import pl.signalbus.dto.VariableDTOVaadin;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.service.request.VariableRequest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

class PolishDescriptionCharactersTest {

    // TODO Poprawić validację inputów
    private static final String POLISH_ALPHABET = "ąćęłńóśźżĄĆĘŁŃÓŚŹŻ";

    @Test
    void acceptsPolishLettersAndExistingEmptyDescriptionValues() {
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters(POLISH_ALPHABET));
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters("Zażółć gęślą jaźń: test_123-./+*"));
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters(null));
        assertTrue(FieldCharacterRules.hasValidDescriptionCharacters(""));
    }

    @Test
    void rejectsCharactersOutsideTheDescriptionAlphabet() {
        assertFalse(FieldCharacterRules.hasValidDescriptionCharacters("opis🙂"));
    }

    @Test
    void acceptsPolishDescriptionsInProductionValidationPaths() {
        String description = "Zażółć gęślą jaźń";
        UUID id = UUID.randomUUID();
        ConstraintValidatorContext context = validConstraintContext();

        assertTrue(new DeviceDTOVaadinValidator(1, 32, 512)
                           .isValid(new DeviceDTOVaadin("device", description, id), context));
        assertTrue(new MagistralaDTOVaadinValidator(1, 32, 512)
                           .isValid(new MagistralaDTOVaadin("bus", description, id), context));
        assertTrue(new VariableDTOVaadinValidator(1, 32, 512)
                           .isValid(new VariableDTOVaadin(VariableType._int8_, "variable", description, id), context));

        var limits = new SignalbusProperties.Variable(1, 32, 512);
        assertEquals(description,
                     VariableRequest.create(VariableType._int8_, VariableDirection.input, "variable", description, limits).description());
    }

    private ConstraintValidatorContext validConstraintContext() {
        ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);
        ConstraintViolationBuilder violationBuilder = mock(ConstraintViolationBuilder.class);
        NodeBuilderCustomizableContext nodeBuilder = mock(NodeBuilderCustomizableContext.class);

        lenient().when(context.buildConstraintViolationWithTemplate(anyString())).thenReturn(violationBuilder);
        lenient().when(violationBuilder.addPropertyNode(anyString())).thenReturn(nodeBuilder);
        lenient().when(nodeBuilder.addConstraintViolation()).thenReturn(context);
        return context;
    }
}