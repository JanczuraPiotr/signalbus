package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import pl.signalbus.config.Msg;
import pl.signalbus.model.MagistralaVariable;
import pl.signalbus.model.Magistrala;
import pl.signalbus.repository.MagistralaRepository;
import pl.signalbus.repository.MagistralaRepository.Direction;

import java.util.UUID;

final class MagistralaVariableDialog extends Dialog {

    MagistralaVariableDialog(UUID consoleId, Magistrala magistrala, MagistralaRepository repository, Runnable onSaved) {
        setHeaderTitle(Msg.get("action.console.magistrala.connect"));
        ComboBox<MagistralaVariable> variable = new ComboBox<>(Msg.get("console.magistrala.variable"));
        variable.setItems(repository.findAvailableVariables(consoleId));
        variable.setItemLabelGenerator(MagistralaVariable::label);
        variable.setRequiredIndicatorVisible(true);
        variable.setWidthFull();
        ComboBox<Direction> direction = new ComboBox<>(Msg.get("console.magistrala.direction"));
        direction.setItems(Direction.values());
        direction.setItemLabelGenerator(value -> Msg.get("console.magistrala.direction." + value.name()));
        direction.setRequiredIndicatorVisible(true);
        direction.setWidthFull();
        add(new VerticalLayout(variable, direction));
        getFooter().add(new Button(Msg.get("action.cancel"), event -> close()),
                new Button(Msg.get("action.save"), event -> {
                    if (variable.isEmpty() || direction.isEmpty()) {
                        variable.setInvalid(variable.isEmpty());
                        direction.setInvalid(direction.isEmpty());
                        return;
                    }
                    if (!repository.connectVariable(consoleId, magistrala.id(), variable.getValue().id(), direction.getValue())) {
                        Notification.show(Msg.get("console.magistrala.variable.unavailable"));
                        variable.setItems(repository.findAvailableVariables(consoleId));
                        variable.clear();
                        onSaved.run();
                        return;
                    }
                    close();
                    onSaved.run();
                }));
    }
}