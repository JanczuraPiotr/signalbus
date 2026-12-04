package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Magistrala;
import pl.signalbus.repository.MagistralaRepository;

import java.util.UUID;

final class MagistralaEditorDialog extends Dialog {

  MagistralaEditorDialog(UUID consoleId, Magistrala magistrala, MagistralaRepository magistrale, Runnable onSaved) {
    setHeaderTitle(Msg.get(magistrala == null ? "action.console.magistrala.add" : "action.console.magistrala.edit"));
    TextField name = new TextField(Msg.get("console.magistrala.name"));
    name.setRequiredIndicatorVisible(true);
    name.setWidthFull();
    TextArea description = new TextArea(Msg.get("console.magistrala.description"));
    description.setWidthFull();
    if (magistrala != null) {
      name.setValue(magistrala.name());
      description.setValue(magistrala.description() == null ? "" : magistrala.description());
    }
    add(new VerticalLayout(name, description));
    getFooter().add(
        new Button(Msg.get("action.console.magistrala.cancel"), event -> close()),
        new Button(Msg.get("action.console.magistrala.save"), event -> {
          String value = name.getValue().strip();
          if (value.isEmpty()) {
            name.setErrorMessage(Msg.get("console.magistrala.name.required"));
            name.setInvalid(true);
            return;
          }
          String details = description.isEmpty() ? null : description.getValue();
          if (magistrala == null) {
            magistrale.insert(consoleId, value, details);
          } else if (!magistrale.update(consoleId, magistrala.id(), value, details)) {
            Notification.show(Msg.get("console.magistrala.missing"));
          }
          close();
          onSaved.run();
        }));
  }
}