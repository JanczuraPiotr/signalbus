package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.notification.Notification;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Magistrala;
import pl.signalbus.repository.MagistralaRepository;

import java.util.UUID;

final class MagistralaDeletionDialog extends ConfirmDialog {

  MagistralaDeletionDialog(UUID consoleId, Magistrala magistrala, MagistralaRepository magistrale, Runnable onDeleted) {
    setHeader(Msg.get("action.console.magistrala.delete"));
    setText(Msg.get("console.magistrala.delete.confirm", magistrala.name()));
    setCancelable(true);
    setCancelText(Msg.get("action.console.magistrala.cancel"));
    setConfirmText(Msg.get("action.console.magistrala.delete"));
    setConfirmButtonTheme("error primary");
    addConfirmListener(event -> {
      if (!magistrale.delete(consoleId, magistrala.id())) {
        Notification.show(Msg.get("console.magistrala.missing"));
      }
      onDeleted.run();
    });
  }
}