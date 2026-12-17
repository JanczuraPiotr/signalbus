package pl.signalbus.web.vaadin.console;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H1;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.Msg;
import tool.Note;

@Tag("console-view")
public class SettingsViewTest implements Note {

    private SettingsView settingsView;

    @BeforeEach
    void setUp() {
        UI ui = new UI();
        UI.setCurrent(ui);

        settingsView = new SettingsView();
    }

    @Test
    void init_view_happyPath() {
        var navbar = settingsView.createMenuBar().getItems();
        assertNotNull(navbar);
        assertEquals(1, navbar.size());
        assertEquals(Msg.get("action.console.settings.export"), navbar.getFirst().getText());

        var children = settingsView.getChildren().toList();
        assertEquals(2, children.size());
        assertInstanceOf(H1.class, children.get(0), "Widok powinien zawierać nagłówek H1");
        assertEquals(Msg.get("console.settings.title"), ((H1) children.get(0)).getText());
        assertInstanceOf(FormLayout.class, children.get(1), "Pod nagłówkiem powinien znajdować się formularz");

        var formChildren = children.get(1).getChildren().toList();
        assertEquals(2, formChildren.size());
        assertInstanceOf(Button.class, formChildren.get(0));
        assertEquals(Msg.get("action.console.settings.save"), ((Button) formChildren.get(0)).getText());
        assertInstanceOf(Button.class, formChildren.get(1));
        assertEquals(Msg.get("action.console.settings.cancel"), ((Button) formChildren.get(1)).getText());
    }

    @Test
    void todo() {
        todo("SettingsView — testy jednostkowe",
                "Sprawdzić tytuł i pozycje menu ustawień przekazywane do kontenera.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla SettingsViewTest",
                "Sprawdzić, czy dwie instancje ustawień mogą jednocześnie wyświetlać swoje menu.");
    }
}
