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
import pattern.DevicePattern;
import pl.signalbus.validator.DeviceDTOVaadinValidator;
import tool.MsgMock;
import tool.Note;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceDTOVaadinValidatorTest implements MsgMock, Note {

    private DeviceDTOVaadinValidator validator;

    @Mock
    private ConstraintValidatorContext context;

    @Mock
    private ConstraintViolationBuilder violationBuilder;

    @Mock
    private NodeBuilderCustomizableContext nodeBuilder;

    @BeforeEach
    void setUp() {
        validator = new DeviceDTOVaadinValidator(DevicePattern.NAME_LENGTH_MIN,
                                                 DevicePattern.NAME_LENGTH_MAX,
                                                 DevicePattern.DESCRIPTION_LENGTH_MAX);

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
    void name_with_invalid_space__error() {
        // Given
        var dto = new DeviceDTOVaadin("x x",
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");

    }

    @Test
    void name_with_invalid_tab__error() {
        // Given
        var dto = new DeviceDTOVaadin("x\tx",
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void name_with_invalid_dolar__error() {
        // Given
        var dto = new DeviceDTOVaadin("x$x",
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void description_with_invalid_dolar__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      "x$x",
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.description.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");

    }

    @Test
    void description_with_invalid_xor__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      "x^x",
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.description.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void description_with_invalid_pipe__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      "x|x",
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.description.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");

    }

    @Test
    void description_with_invalid_tab__error() {
        // Given
        var dto = new DeviceDTOVaadin("x^x",
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);
        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.characters");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldReturnTrueWhenValuesAreValid() {
        var dtoMin = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                         DevicePattern.DESCRIPTION_NULL,
                                         ConsolePattern.ID);
        var dtoMax = new DeviceDTOVaadin(DevicePattern.NAME_MAX,
                                         DevicePattern.DESCRIPTION_MAX,
                                         ConsolePattern.ID);

        assertTrue(validator.isValid(dtoMin, context));
        assertTrue(validator.isValid(dtoMax, context));
        verify(context, never()).buildConstraintViolationWithTemplate(anyString());
    }

    @Test
    void shouldFailWhenNameIsNull() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_NULL,
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsBlank() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_BLANK,
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.none");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooShort() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_BELOW_MIN,
                                      DevicePattern.DESCRIPTION_MAX,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(context).buildConstraintViolationWithTemplate("device.name.e.size");
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenNameIsTooLong() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_ABOVE_MAX,
                                      DevicePattern.DESCRIPTION,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.name.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("name");
    }

    @Test
    void shouldFailWhenDescriptionIsTooLong() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      DevicePattern.DESCRIPTION_ABOVE_MAX,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate("device.description.e.size");
        verify(violationBuilder, times(1)).addPropertyNode(anyString());
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsNullAndDescriptionIsTooLong() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_NULL,
                                      DevicePattern.DESCRIPTION_ABOVE_MAX,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("device.name.e.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("device.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void shouldFailAndReportBothErrorsWhenNameIsTooShortAndDescriptionIsTooLong() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_BELOW_MIN,
                                      DevicePattern.DESCRIPTION_ABOVE_MAX,
                                      ConsolePattern.ID);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("device.name.e.size");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("device.description.e.size");
        verify(violationBuilder).addPropertyNode("description");
    }

    @Test
    void name_null__description_null__consoleId_null__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_NULL,
                                      DevicePattern.DESCRIPTION_NULL,
                                      ConsolePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(2)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("device.name.e.none");
        verify(violationBuilder).addPropertyNode("name");

        verify(context).buildConstraintViolationWithTemplate("device.console.e.none");
        verify(violationBuilder).addPropertyNode("consoleId");
    }

    @Test
    void name_ok__description_null__consoleId_null__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      DevicePattern.DESCRIPTION_NULL,
                                      ConsolePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(1)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("device.console.e.none");
        verify(violationBuilder).addPropertyNode("consoleId");
    }

    @Test
    void name_ok__description_ok__consoleId_null__error() {
        // Given
        var dto = new DeviceDTOVaadin(DevicePattern.NAME_MIN,
                                      DevicePattern.DESCRIPTION_MAX,
                                      ConsolePattern.ID_NULL);

        // When
        boolean result = validator.isValid(dto, context);

        // Then
        assertFalse(result);
        verify(context).disableDefaultConstraintViolation();

        verify(violationBuilder, times(1)).addPropertyNode(anyString());

        verify(context).buildConstraintViolationWithTemplate("device.console.e.none");
        verify(violationBuilder).addPropertyNode("consoleId");
    }
}
