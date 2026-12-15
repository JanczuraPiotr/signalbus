package pl.signalbus.dto;

import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
                                             null);
        var dtoMax = new MagistralaDTOVaadin(MagistralaPattern.NAME_MAX,
                                             MagistralaPattern.DESCRIPTION_MAX,
                                             null);

        assertTrue(validator.isValid(dtoMin, context));
        assertTrue(validator.isValid(dtoMax, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldFailWhenNameIsNull() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_NULL,
                                          MagistralaPattern.DESCRIPTION,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BLANK,
                                          MagistralaPattern.DESCRIPTION,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooShort() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BELOW_MIN,
                                          MagistralaPattern.DESCRIPTION_MAX,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_ABOVE_MAX,
                                          MagistralaPattern.DESCRIPTION,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_MIN,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("magistrala.e.description");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsNullAndDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_NULL,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("magistrala.e.description");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsTooShortAndDescriptionIsTooLong() {
        // Given
        var dto = new MagistralaDTOVaadin(MagistralaPattern.NAME_BELOW_MIN,
                                          MagistralaPattern.DESCRIPTION_ABOVE_MAX,
                                          null);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("magistrala.e.name.size");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("magistrala.e.description");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void todo() {
        todo("MagistralaDTOVaadinValidator — brakujące przypadki",
                "Sprawdzić wymagany consoleId: poprawny identyfikator oraz null z błędem przypisanym do pola consoleId.",
                "Zweryfikować łączne błędy identyfikatora, nazwy i opisu; obecne przypadki przekazują null także dla poprawnych danych.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaDTOVaadinValidatorTest",
                "Sprawdzić, czy opis magistrali o dokładnie maksymalnej długości przechodzi walidację przy poprawnej nazwie i consoleId.");
    }
}
