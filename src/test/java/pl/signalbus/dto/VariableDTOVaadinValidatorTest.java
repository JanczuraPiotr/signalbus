package pl.signalbus.dto;

import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pattern.DevicePattern;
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
    void name_with_invalid_xor__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        "x^x",
                                        VariablePattern.DESCRIPTION,
                                        DevicePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");

    }

    @Test
    void name_with_invalid_tab__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        "x\tx",
                                        VariablePattern.DESCRIPTION,
                                        DevicePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void name_with_invalid_dolar__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        "x$x",
                                        VariablePattern.DESCRIPTION,
                                        DevicePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void description_with_invalid_dolar__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        "x$x",
                                        DevicePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.description.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");

    }

    @Test
    void description_with_invalid_xor__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        "x^x",
                                        DevicePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.description.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldReturnTrueWhenValuesAreValid() {
        var dtoMin = new VariableDTOVaadin(VariableType._int8_,
                                           VariablePattern.NAME_MIN,
                                           null,
                                           DevicePattern.ID_DEFAULT);
        var dtoMax = new VariableDTOVaadin(VariableType._int8_,
                                           VariablePattern.NAME_MAX,
                                           VariablePattern.DESCRIPTION_MAX,
                                           DevicePattern.ID_DEFAULT);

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
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BLANK,
                                        VariablePattern.DESCRIPTION,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooShort() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BELOW_MIN,
                                        VariablePattern.DESCRIPTION_MAX,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_ABOVE_MAX,
                                        VariablePattern.DESCRIPTION,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.name.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("variable.description.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsNullAndDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_NULL,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.name.e.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("variable.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsTooShortAndDescriptionIsTooLong() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_BELOW_MIN,
                                        VariablePattern.DESCRIPTION_ABOVE_MAX,
                                        DevicePattern.ID_DEFAULT);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.name.e.size");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("variable.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailWhenDeviceIdIsNull() {
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_NULL,
                                        DevicePattern.ID_NULL);

        assertFalse(validator.isValid(dto, context));
        verify(context).buildConstraintViolationWithTemplate("variable.device.e.none");
        verify(violationBuilder).addPropertyNode("deviceId");
    }


    @Test
    void name_null__description_null__consoleId_null__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_NULL,
                                        VariablePattern.DESCRIPTION_NULL,
                                        DevicePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.name.e.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("variable.device.e.none");
        verify(violationBuilder).addPropertyNode("deviceId");
    }

    @Test
    void name_ok__description_null__consoleId_null__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_NULL,
                                        DevicePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(1)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.device.e.none");
        verify(violationBuilder).addPropertyNode("deviceId");
    }

    @Test
    void name_ok__description_ok__consoleId_null__error() {
        // Given
        var dto = new VariableDTOVaadin(VariableType._int8_,
                                        VariablePattern.NAME_MIN,
                                        VariablePattern.DESCRIPTION_MAX,
                                        DevicePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(1)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("variable.device.e.none");
        verify(violationBuilder).addPropertyNode("deviceId");
    }
}
