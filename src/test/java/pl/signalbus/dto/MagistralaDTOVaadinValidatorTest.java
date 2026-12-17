package pl.signalbus.dto;

import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pattern.ConsolePattern;
import pattern.MagistralaPattern;
import pl.signalbus.validator.MagistralaDTOVaadinValidator;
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
class MagistralaDTOVaadinValidatorTest implements MsgMock, Note {

    private MagistralaDTOVaadinValidator validator;

    @Mock
    private ConstraintValidatorContext context;

    @Mock
    private ConstraintViolationBuilder violationBuilder;

    @Mock
    private NodeBuilderCustomizableContext nodeBuilder;

    @BeforeEach
    void setUp() {
        validator = new MagistralaDTOVaadinValidator(MagistralaPattern.NAME_LENGTH_MIN,
                                                     MagistralaPattern.NAME_LENGTH_MAX,
                                                     MagistralaPattern.DESCRIPTION_LENGTH_MAX);

        lenient().when(context.buildConstraintViolationWithTemplate(anyString()))
                 .thenReturn(violationBuilder)
        ;
        lenient().when(violationBuilder.addPropertyNode(anyString()))
                 .thenReturn(nodeBuilder)
        ;
        lenient().when(nodeBuilder.addConstraintViolation())
                 .thenReturn(context)
        ;
    }

    @Test
    void shouldReturnTrueWhenObjectIsNull() {
        assertTrue(validator.isValid(null, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldReturnTrueWhenValuesAreValid() {
        var dtoMin = new MagistralaDTOVaadin(MagistralaPattern.NAME_MIN,
                                             MagistralaPattern.DESCRIPTION,
                                             ConsolePattern.ID);
        var dtoMax = new MagistralaDTOVaadin(MagistralaPattern.NAME_MAX,
                                             MagistralaPattern.DESCRIPTION_MAX,
                                             ConsolePattern.ID);
        var dtoFormattedDescription = new MagistralaDTOVaadin("a_",
                                                              "a.,\t\n",
                                                              ConsolePattern.ID);

        assertTrue(validator.isValid(dtoMin, context));
        assertTrue(validator.isValid(dtoMax, context));
        assertTrue(validator.isValid(dtoFormattedDescription, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldFailWhenNameIsNull() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_NULL,
                                          MagistralaPattern.DESCRIPTION,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BLANK,
                                          MagistralaPattern.DESCRIPTION,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooShort() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BELOW_MIN,
                                          MagistralaPattern.DESCRIPTION_MAX,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_ABOVE_MAX,
                                          MagistralaPattern.DESCRIPTION,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_MIN,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.description.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsNullAndDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_NULL,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("magistrala.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsTooShortAndDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BELOW_MIN,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.size");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("magistrala.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailWhenNameContainsDisallowedCharacters() {
        var dto = new MagistralaDTOVaadin("a!",
                                          MagistralaPattern.DESCRIPTION_NULL,
                                          ConsolePattern.ID);

        assertFalse(validator.isValid(dto, context));
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.characters");
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionContainsDisallowedCharacters() {
        var dto = new MagistralaDTOVaadin("a b",
                                          MagistralaPattern.DESCRIPTION,
                                          ConsolePattern.ID);

        assertFalse(validator.isValid(dto, context));
        verify(context).buildConstraintViolationWithTemplate("magistrala.name.e.characters");
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenConsoleIdIsNull() {
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_MIN,
                                          MagistralaPattern.DESCRIPTION_NULL,
                                          null);

        assertFalse(validator.isValid(dto, context));
        verify(context).buildConstraintViolationWithTemplate("magistrala.console.e.none");
        verify(violationBuilder).addPropertyNode("consoleId");
    }

    @Test
    void todo() {
        todo("MagistralaDTOVaadinValidator — brakujące przypadki",
                "Sprawdzić wymagany consoleId: poprawny identyfikator oraz null z błędem przypisanym do pola consoleId.",
                "Zweryfikować łączne błędy identyfikatora, nazwy i opisu.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaDTOVaadinValidatorTest",
                "Sprawdzić, czy opis magistrali o dokładnie maksymalnej długości przechodzi walidację przy poprawnej nazwie i consoleId.");
    }
}
