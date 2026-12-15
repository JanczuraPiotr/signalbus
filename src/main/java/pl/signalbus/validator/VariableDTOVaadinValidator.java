package pl.signalbus.validator;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pl.signalbus.config.Msg;
import pl.signalbus.dto.VariableDTOVaadin;

@Component
public class VariableDTOVaadinValidator implements ConstraintValidator<VariableDTOVaadinValid, VariableDTOVaadin> {


    private final int nameMinLength;
    private final int nameMaxLength;
    private final int descriptionMaxLength;

    public VariableDTOVaadinValidator(
            @Value("${signalbus.variable.name.min-length:1}") int nameMinLength,
            @Value("${signalbus.variable.name.max-length:32}") int nameMaxLength,
            @Value("${signalbus.variable.description.max-length:512}") int descriptionMaxLength
    ) {
        this.nameMinLength = nameMinLength;
        this.nameMaxLength = nameMaxLength;
        this.descriptionMaxLength = descriptionMaxLength;
    }

    @Override
    public boolean isValid(VariableDTOVaadin request, ConstraintValidatorContext context) {
        if (request == null) {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (request.name() == null || request.name().isBlank()) {
            context.buildConstraintViolationWithTemplate(Msg.get("variable.e.name.none"))
                   .addPropertyNode("name")
                   .addConstraintViolation()
            ;
            valid = false;
        } else {
            int len = request.name().length();
            if (len < nameMinLength || len > nameMaxLength) {
                context.buildConstraintViolationWithTemplate(Msg.get("variable.e.name.size",
                                                                     nameMinLength,
                                                                     nameMaxLength))
                       .addPropertyNode("name")
                       .addConstraintViolation()
                ;
                valid = false;
            }
        }

        if (request.description() != null && request.description().length() > descriptionMaxLength) {
            context.buildConstraintViolationWithTemplate(Msg.get("variable.e.description", descriptionMaxLength))
                   .addPropertyNode("description")
                   .addConstraintViolation()
            ;
            valid = false;
        }

        if (request.deviceId() == null) {
            context.buildConstraintViolationWithTemplate(Msg.get("variable.e.device.none"))
                   .addPropertyNode("deviceId")
                   .addConstraintViolation()
            ;
            valid = false;
        }

        return valid;
    }
}

