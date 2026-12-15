package pl.signalbus.dto;

import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pattern.VariablePattern;
import pl.signalbus.model.VariableType;
import pl.signalbus.validator.VariableDTOVaadinValidator;
import tool.MsgMock;
import tool.Note;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class VariableDTOVaadinValidatorTest implements MsgMock, Note {

    private VariableDTOVaadinValidator validator;

    @Mock
    private ConstraintValidatorContext context;

    @Mock
    private ConstraintViolationBuilder violationBuilder;

    @Mock
    private NodeBuilderCustomizableContext nodeBuilder;

    @BeforeEach
    void setUp() {
        validator = new VariableDTOVaadinValidator(VariablePattern.NAME_LENGTH_MIN,
                                                 VariablePattern.NAME_LENGTH_MAX,
                                                 VariablePattern.DESCRIPTION_LENGTH_MAX);

        lenient().when(context.buildConstraintViolationWithTemplate(anyString())).thenReturn(violationBuilder);
        lenient().when(violationBuilder.addPropertyNode(anyString())).thenReturn(nodeBuilder);
        lenient().when(nodeBuilder.addConstraintViolation()).thenReturn(context);
    }

    @Test
    void shouldReturnTrueWhenObjectIsNull() {
        assertTrue(validator.isValid(null, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldReturnTrueWhenValuesAreValid() {
        var dtoMin = new VariableDTOVaadin(VariableType._int8_,
                                           VariablePattern.NAME_MIN,
                                           null,
                                           null);
        var dtoMax = new VariableDTOVaadin(VariableType._int8_,
                                           VariablePattern.NAME_MAX,
                                           VariablePattern.DESCRIPTION_MAX,
                                           null);

        assertTrue(validator.isValid(dtoMin, context));
        assertTrue(validator.isValid(dtoMax, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldFailWhenNameIsNull() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_NULL,
                                        VariablePattern.DESCRIPTION,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.e.name.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BLANK,
                                        VariablePattern.DESCRIPTION,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.e.name.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooShort() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BELOW_MIN,
                                        VariablePattern.DESCRIPTION_MAX,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.e.name.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_ABOVE_MAX,
                                        VariablePattern.DESCRIPTION,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.e.name.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.e.description");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsNullAndDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_NULL,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.e.name.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("variable.e.description");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsTooShortAndDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BELOW_MIN,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.e.name.size");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("variable.e.description");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void todo() {
        todo("VariableDTOVaadinValidator — brakujące przypadki",
                "Sprawdzić wymagany deviceId: poprawny identyfikator oraz null z błędem przypisanym do pola deviceId.",
                "Zweryfikować łączne błędy identyfikatora, nazwy i opisu; obecne przypadki przekazują null także dla poprawnych danych.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableDTOVaadinValidatorTest",
                "Sprawdzić, czy nazwa zmiennej złożona ze spacji i tabulatorów daje tylko jeden błąd pola name.");
    }
}
