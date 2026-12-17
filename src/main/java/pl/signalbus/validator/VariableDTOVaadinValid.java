package pl.signalbus.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = VariableDTOVaadinValidator.class)
public @interface VariableDTOVaadinValid {
    String message() default "Nieprawidłowe dane definicji zmiennej";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
