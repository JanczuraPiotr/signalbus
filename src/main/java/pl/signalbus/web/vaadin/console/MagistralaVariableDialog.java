package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.MagistralaVariableDao;
import pl.signalbus.model.Magistrala;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.orm.OrmFactory;
import pl.signalbus.orm.VariableOrm;

import java.util.UUID;

final class MagistralaVariableDialog extends Dialog {

    MagistralaVariableDialog(UUID consoleId,
                             Magistrala magistrala,
                             MagistralaDao magistralaDao,
                             MagistralaVariableDao magistralaVariableDao,
                             Runnable onSaved) {
        setHeaderTitle(Msg.get("action.console.magistrala.connect"));

        ComboBox<Variable> variable = new ComboBox<>(Msg.get("console.magistrala.variable"));
        variable.setItems(magistralaDao.findAvailableVariables(consoleId));
        variable.setItemLabelGenerator(Variable::name);
        variable.setRequiredIndicatorVisible(true);
        variable.setWidthFull();

        ComboBox<VariableDirection> direction = new ComboBox<>(Msg.get("console.magistrala.direction"));
        direction.setItems(VariableDirection.values());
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
                    if (!magistralaVariableDao.connectVariable(magistrala.id(), variable.getValue().id())) {
                        Notification.show(Msg.get("console.magistrala.variable.unavailable"));
                        variable.setItems(magistralaDao.findAvailableVariables(consoleId));
                        variable.clear();
                        onSaved.run();
                        return;
                    }
                    close();
                    onSaved.run();
                }));
    }
}