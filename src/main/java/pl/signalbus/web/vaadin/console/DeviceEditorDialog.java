package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Device;
import pl.signalbus.repository.DeviceRepository;

import java.util.UUID;

final class DeviceEditorDialog extends Dialog {

  DeviceEditorDialog(UUID consoleId, Device device, DeviceRepository devices, Runnable onSaved) {
    setHeaderTitle(Msg.get(device == null ? "action.console.device.add" : "action.console.device.edit"));

    TextField name = new TextField(Msg.get("console.device.name"));
    name.setRequiredIndicatorVisible(true);
    name.setMaxLength(32);
    name.setWidthFull();

    TextArea description = new TextArea(Msg.get("console.device.description"));
    description.setMaxLength(1024);
    description.setWidthFull();
    if (device != null) {
      name.setValue(device.name());
      description.setValue(device.description() == null ? "" : device.description());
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
              if (device == null) {
                devices.insert(consoleId, deviceName, deviceDescription);
              } else if (!devices.update(consoleId, device.id(), deviceName, deviceDescription)) {
                Notification.show(Msg.get("console.device.missing"));
              }

              close();
              onSaved.run();
            }));
  }
}
