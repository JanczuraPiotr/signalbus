package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import pl.signalbus.config.Msg;
import pl.signalbus.config.SignalbusProperties;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.service.request.VariableRequest;
import pl.signalbus.validator.FieldCharacterRules;

import java.util.Optional;

final class VariableForm extends FormLayout {

  private final TextField name = new TextField(Msg.get("console.variable.name"));
  private final ComboBox<VariableType> type = new ComboBox<>(Msg.get("console.variable.type"));
  private final RadioButtonGroup<VariableDirection> direction = new RadioButtonGroup<>(Msg.get("console.variable.direction"));
  private final TextArea description = new TextArea(Msg.get("console.variable.description"));
  private final Binder<Fields> binder = new Binder<>();
  private final SignalbusProperties.Variable properties;

  VariableForm(Variable variable, SignalbusProperties.Variable properties) {
    this.properties = properties;
    setResponsiveSteps(new ResponsiveStep("0", 2));
    direction.setItems(VariableDirection.values());
    direction.setItemLabelGenerator(value -> switch (value) {
      case input -> "Input";
      case output -> "Output";
    });
    type.setItems(VariableType.values());
    name.setMaxLength(this.properties.maxNameLength());
    description.setMaxLength(this.properties.maxDescriptionLength());

    binder.forField(name)
        .asRequired(Msg.get("console.variable.name.required"))
        .withValidator(value -> !value.isBlank(), Msg.get("console.variable.name.required"))
        .withValidator(value -> value == null || value.isBlank() || FieldCharacterRules.hasValidNameCharacters(value),
            Msg.get("e.i.variable.name.characters"))
        .withValidator(value -> value == null || value.length() <= this.properties.maxNameLength(),
            Msg.get("e.i.variable.name.length", 1, this.properties.maxNameLength()))
        .bind(fields -> fields.name, (fields, value) -> fields.name = value);
    binder.forField(type)
        .asRequired(Msg.get("console.variable.type.required"))
        .bind(fields -> fields.type, (fields, value) -> fields.type = value);
    binder.forField(direction)
        .asRequired(Msg.get("console.variable.direction.required"))
        .bind(fields -> fields.direction, (fields, value) -> fields.direction = value);
    binder.forField(description)
        .withValidator(value -> value == null || FieldCharacterRules.hasValidDescriptionCharacters(value),
            Msg.get("e.i.variable.description.characters"))
        .withValidator(value -> value == null || value.length() <= this.properties.maxDescriptionLength(),
            Msg.get("e.i.variable.description.length", this.properties.maxDescriptionLength()))
        .bind(fields -> fields.description, (fields, value) -> fields.description = value);

    direction.setValue(variable == null ? VariableDirection.input : variable.direction());
    if (variable == null) {
      type.setValue(VariableType.DEFAULT);
    } else {
      name.setValue(variable.name());
      type.setValue(variable.type());
      description.setValue(variable.description() == null ? "" : variable.description());
    }
    add(name, 2);
    add(type, direction);
    add(description, 2);
  }

  Optional<VariableRequest> validate() {
    Fields fields = new Fields();
    if (!binder.writeBeanIfValid(fields)) {
      return Optional.empty();
    }
    return Optional.of(VariableRequest.create(fields.type, fields.direction, fields.name, fields.description, properties));
  }

  private static final class Fields {
    private String name;
    private VariableType type;
    private VariableDirection direction;
    private String description;
  }
}
