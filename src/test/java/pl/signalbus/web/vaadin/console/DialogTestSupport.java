package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import pl.signalbus.config.Msg;

final class DialogTestSupport {
    static Button saveButton(Dialog dialog, String key) {
        return dialog.getFooter().getElement().getChildren()
                .flatMap(element -> element.getComponent().stream())
                .filter(Button.class::isInstance)
                .map(Button.class::cast)
                .filter(button -> Msg.get(key).equals(button.getText()))
                .findFirst().orElseThrow();
    }
}
