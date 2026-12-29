package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.notification.Notification;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Variable;
import pl.signalbus.service.VariableServiceImpl;

final class VariableDeletionDialog extends ConfirmDialog {

  VariableDeletionDialog(Variable variable, VariableServiceImpl variables, Runnable onDeleted) {
    setHeader(Msg.get("action.console.variable.delete"));
    setText(Msg.get("console.variable.delete.confirm", variable.name()));
    setCancelable(true);
    setCancelText(Msg.get("action.console.device.cancel"));
    setConfirmText(Msg.get("action.console.variable.delete"));
    setConfirmButtonTheme("error primary");
    addConfirmListener(event -> {
      if (variables.delete(variable.id()) != null) {
        Notification.show(Msg.get("console.variable.missing"));
      }
      onDeleted.run();
    });
  }
}