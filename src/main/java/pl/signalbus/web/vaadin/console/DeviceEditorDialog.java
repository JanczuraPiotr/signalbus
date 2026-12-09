package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import pl.signalbus.config.Msg;
import pl.signalbus.model.DeviceRecord;
import pl.signalbus.dao.DeviceDaoImpl;

import java.util.UUID;

final class DeviceEditorDialog extends Dialog {

  DeviceEditorDialog(UUID consoleId, DeviceRecord deviceRecord, DeviceDaoImpl devices, Runnable onSaved) {
    setHeaderTitle(Msg.get(deviceRecord == null ? "action.console.device.add" : "action.console.device.edit"));

    TextField name = new TextField(Msg.get("console.device.name"));
    name.setRequiredIndicatorVisible(true);
    name.setMaxLength(32);
    name.setWidthFull();

    TextArea description = new TextArea(Msg.get("console.device.description"));
    description.setMaxLength(1024);
    description.setWidthFull();
    if (deviceRecord != null) {
      name.setValue(deviceRecord.name());
      description.setValue(deviceRecord.description() == null ? "" : deviceRecord.description());
    }

    add(new VerticalLayout(name, description));

    getFooter()
        .add(
            new Button(Msg.get("action.console.device.cancel"), event -> close()),
            new Button(Msg.get("action.console.device.save"), event -> {
              String deviceName = name.getValue()
                  .strip();
              if (deviceName.isEmpty()) {
                name.setErrorMessage(Msg.get("console.device.name.required"));
                name.setInvalid(true);
                return;
              }

              String deviceDescription = description.isEmpty() ? null : description.getValue();
              if (deviceRecord == null) {
                devices.insert(consoleId, deviceName, deviceDescription);
              } else if (!devices.update(consoleId, deviceRecord.id(), deviceName, deviceDescription)) {
                Notification.show(Msg.get("console.device.missing"));
              }

              close();
              onSaved.run();
            }));
  }
}
