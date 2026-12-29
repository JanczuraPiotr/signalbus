package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;
import pl.signalbus.service.VariableServiceImpl;

final class VariableEditorDialog extends Dialog {

  VariableEditorDialog(Device deviceRecord, Variable variable, VariableServiceImpl variables, Runnable onSaved) {
    setHeaderTitle(Msg.get(variable == null ? "action.console.variable.add" : "action.console.variable.edit"));
    VariableForm form = new VariableForm(variable, variables.limits()); // TODO limity powinny być brane z konfiguracji ?
    add(form);
    getFooter()
        .add(
            new Button(Msg.get("action.console.device.cancel"), event -> close()),
            new Button(Msg.get("action.console.device.save"), event -> {
              var request = form.validate().orElse(null);
              if (request == null) {
                return;
              }
              if (variable == null) {
                variables.add(deviceRecord.id(), request.type(), request.direction(), request.name(), request.description());
              } else if (variables.update(variable.id(),
                                          request.type(),
                                          request.direction(),
                                          request.name(),
                                          request.description()) != null
              ) {
                Notification.show(Msg.get("console.variable.missing"));
              }
              onSaved.run();
              close();
            }));
  }
}
