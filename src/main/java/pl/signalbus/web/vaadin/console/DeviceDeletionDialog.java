package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.notification.Notification;
import pl.signalbus.config.Msg;
import pl.signalbus.model.DeviceRecord;
import pl.signalbus.dao.DeviceDaoImpl;

import java.util.UUID;

final class DeviceDeletionDialog extends ConfirmDialog {

  DeviceDeletionDialog(UUID consoleId, DeviceRecord deviceRecord, DeviceDaoImpl devices, Runnable onDeleted) {
    setHeader(Msg.get("action.console.device.delete"));
    setText(Msg.get("console.device.delete.confirm", deviceRecord.name()));
    setCancelable(true);
    setCancelText(Msg.get("action.console.device.cancel"));
    setConfirmText(Msg.get("action.console.device.delete"));
    setConfirmButtonTheme("error primary");
    addConfirmListener(event -> {
      if (!devices.delete(consoleId, deviceRecord.id())) {
        Notification.show(Msg.get("console.device.missing"));
      }
      onDeleted.run();
    });
  }
}