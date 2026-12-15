package pl.signalbus.web.vaadin.console;

import com.github.mvysny.kaributesting.v10.MockVaadin;
import com.github.mvysny.kaributesting.v10.Routes;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.MagistralaVariable;
import pl.signalbus.dao.MagistralaDaoImpl;
import tool.Note;

import java.util.UUID;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static com.github.mvysny.kaributesting.v10.LocatorJ._get;
import static org.mockito.Mockito.*;

@Tag("console-view")
class MagistralaViewTest implements Note {

    private MagistralaView magistralaView;
    private MagistralaDaoImpl magistrale;
    private final UUID consoleId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        MockVaadin.setup(new Routes().autoDiscoverViews("pl.signalbus"));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(consoleId.toString(), "password"));
        magistrale = mock(MagistralaDaoImpl.class);
        magistralaView = new MagistralaView(magistrale);
        UI.getCurrent().add(magistralaView);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
        MockVaadin.tearDown();
    }

    @Test
    void init_view_happyPath() {
        var navbar = magistralaView.createMenuBar().getItems();
        assertNotNull(navbar);
        assertEquals(1, navbar.size());
        assertEquals(Msg.get("action.console.magistrala.add"), navbar.get(0).getText());


        H1 title = ComponentUtil.streamDescendants(magistralaView)
                                          .filter(H1.class::isInstance)
                                          .map(H1.class::cast)
                                          .findFirst().orElseThrow();
        assertEquals(Msg.get("console.magistrala.title"), title.getText());
        assertTrue(magistralaView.getChildren().anyMatch(Grid.class::isInstance));
        verify(magistrale).findAll(consoleId);
        todo("AI");
    }

    @Test
    void editorValidatesAndSaves() {
        AtomicInteger refreshes = new AtomicInteger();
        MagistralaEditorDialog dialog = new MagistralaEditorDialog(consoleId, null, magistrale, refreshes::incrementAndGet);
        dialog.open();
        TextField name = (TextField) ComponentUtil.streamDescendants(dialog)
                .filter(TextField.class::isInstance).findFirst().orElseThrow();
        Button save = _get(Button.class, spec -> spec.withPredicate(
                button -> button.getText().equals(Msg.get("action.console.magistrala.save"))));
        name.setValue("  ");
        save.click();
        assertTrue(name.isInvalid());
        verify(magistrale, never()).insert(any(), any(), any());
        name.setValue(" magistrala ");
        save.click();
        verify(magistrale).insert(consoleId, "magistrala", null);
        assertEquals(1, refreshes.get());
    }

    @Test
    void editAndDeleteUseConsoleId() {
        Magistrala item = new Magistrala(42L, "stara", null, consoleId);
        AtomicInteger refreshes = new AtomicInteger();
        when(magistrale.update(consoleId, 42L, "nowa", null)).thenReturn(true);
        when(magistrale.delete(consoleId, 42L)).thenReturn(true);
        MagistralaEditorDialog editor = new MagistralaEditorDialog(consoleId, item, magistrale, refreshes::incrementAndGet);
        editor.open();
        TextField name = (TextField) ComponentUtil.streamDescendants(editor)
                .filter(TextField.class::isInstance).findFirst().orElseThrow();
        assertEquals("stara", name.getValue());
        name.setValue("nowa");
        _get(Button.class, spec -> spec.withPredicate(
                button -> button.getText().equals(Msg.get("action.console.magistrala.save")))).click();
        verify(magistrale).update(consoleId, 42L, "nowa", null);
        MagistralaDeletionDialog deletion = new MagistralaDeletionDialog(consoleId, item, magistrale, refreshes::incrementAndGet);
        verify(magistrale, never()).delete(consoleId, 42L);
        ComponentUtil.fireEvent(deletion, new ConfirmDialog.ConfirmEvent(deletion, true));
        verify(magistrale).delete(consoleId, 42L);
        assertEquals(2, refreshes.get());
        todo("AI");
    }

    @Test
    void connectDialogValidatesAndSaves() {
        var variable = new MagistralaVariable(7L, "temperatura", "czujnik", UUID.randomUUID());
        when(magistrale.findAvailableVariables(consoleId)).thenReturn(List.of(variable));
        when(magistrale.connectVariable(consoleId, 42L, 7L, MagistralaDaoImpl.Direction.input)).thenReturn(true);
        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(consoleId, new Magistrala(42L, "bus", null, consoleId), magistrale, refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog).filter(ComboBox.class::isInstance).map(ComboBox.class::cast).toList();
        Button save = _get(Button.class, spec -> spec.withPredicate(button -> button.getText().equals(Msg.get("action.save"))));
        save.click();
        assertTrue(fields.get(0).isInvalid());
        verify(magistrale, never()).connectVariable(any(), anyLong(), anyLong(), any());
        fields.get(0).setValue(variable);
        fields.get(1).setValue(MagistralaDaoImpl.Direction.input);
        save.click();
        verify(magistrale).connectVariable(consoleId, 42L, 7L, MagistralaDaoImpl.Direction.input);
        assertEquals(1, refreshes.get());
        todo("AI");
    }

    @Test
    void connectDialogRefreshesWhenVariableIsNoLongerAvailable() {
        var variable = new MagistralaVariable(7L, "temperatura", "czujnik", UUID.randomUUID());
        when(magistrale.findAvailableVariables(consoleId)).thenReturn(List.of(variable), List.of());
        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(consoleId, new Magistrala(42L, "bus", null, consoleId), magistrale, refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog).filter(ComboBox.class::isInstance).map(ComboBox.class::cast).toList();
        fields.get(0).setValue(variable);
        fields.get(1).setValue(MagistralaDaoImpl.Direction.output);
        _get(Button.class, spec -> spec.withPredicate(button -> button.getText().equals(Msg.get("action.save")))).click();
        assertTrue(dialog.isOpened());
        assertTrue(fields.get(0).isEmpty());
        assertEquals(1, refreshes.get());
        verify(magistrale, times(2)).findAvailableVariables(consoleId);
        todo("AI");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaViewTest",
                "Usunąć ostatnią magistralę i sprawdzić wyczyszczenie listy powiązanych zmiennych.");
    }
}
