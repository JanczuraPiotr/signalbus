package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import tool.Note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VariableFormTest implements Note {

    private static final SignalbusProperties.Variable LIMITS = new SignalbusProperties.Variable(2, 8, 8);

    @Test
    void acceptsPermittedCharactersAndPreservesTheName() {
        var form = new VariableForm(null, LIMITS);
        nameField(form).setValue("A_09");
        descriptionField(form).setValue("a.,\t\n");

        var request = form.validate().orElseThrow();

        assertEquals("A_09", request.name());
        assertEquals("a.,\t\n", request.description());
        assertEquals(VariableDirection.input, request.direction());
        assertEquals(VariableType.DEFAULT, request.type());

        todo("Przemyśleć walidację formularza");
    }

    @Test
    void rejectsDisallowedCharactersInNameAndDescription() {
        var form = new VariableForm(null, LIMITS);
        nameField(form).setValue("a b");
        descriptionField(form).setValue("a b");

        assertTrue(form.validate().isEmpty());
        todo("Przemyśleć walidację formularza");
    }

    @Test
    @SuppressWarnings("unchecked")
    void loadsAndChangesDirection() {
        var variable = new Variable(1, VariableType.DEFAULT, VariableDirection.output, "temp", null, null, null);
        var form = new VariableForm(variable, LIMITS);
        var direction = (RadioButtonGroup<VariableDirection>) form.getChildren()
                .filter(RadioButtonGroup.class::isInstance).findFirst().orElseThrow();

        assertEquals(VariableDirection.output, direction.getValue());
        direction.setValue(VariableDirection.input);
        assertEquals(VariableDirection.input, form.validate().orElseThrow().direction());
        todo("Przemyśleć walidację formularza");
    }

    private static TextField nameField(VariableForm form) {
        return form.getChildren()
                   .filter(TextField.class::isInstance)
                   .map(TextField.class::cast)
                   .findFirst()
                   .orElseThrow();
    }

    private static TextArea descriptionField(VariableForm form) {
        return form.getChildren()
                   .filter(TextArea.class::isInstance)
                   .map(TextArea.class::cast)
                   .findFirst()
                   .orElseThrow();
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla VariableFormTest",
                "Wczytać kolejno dwie zmienne i sprawdzić, czy null w drugim opisie usuwa poprzedni tekst.");
    }
}
