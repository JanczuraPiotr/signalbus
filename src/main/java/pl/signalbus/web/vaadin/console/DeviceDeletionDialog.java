package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.notification.Notification;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.DeviceDao;
import pl.signalbus.model.Device;

final class DeviceDeletionDialog extends ConfirmDialog {

  DeviceDeletionDialog(Device deviceRecord, DeviceDao devices, Runnable onDeleted) {
    setHeader(Msg.get("action.console.device.delete"));
    setText(Msg.get("console.device.delete.confirm", deviceRecord.name()));
    setCancelable(true);
    setCancelText(Msg.get("action.console.device.cancel"));
    setConfirmText(Msg.get("action.console.device.delete"));
    setConfirmButtonTheme("error primary");
    addConfirmListener(event -> {
      if (devices.delete(deviceRecord.id()) != null) {
        Notification.show(Msg.get("console.device.missing"));
      }
      onDeleted.run();
    });
  }
}