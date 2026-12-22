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
import pattern.ConsolePattern;
import pattern.MagistralaPattern;
import pattern.MagistralaVariablePattern;
import pattern.VariablePattern;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Magistrala;
import pl.signalbus.dao.MagistralaDaoImpl;
import tool.Note;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static com.github.mvysny.kaributesting.v10.LocatorJ._get;
import static org.mockito.Mockito.*;

@Tag("console-view")
class MagistralaViewTest implements Note {
    private static class VariableP extends VariablePattern {};
    private static class MagistralaP extends MagistralaPattern {};
    private static class MagistralaVariableP extends MagistralaVariablePattern {};
    private static class ConsoleP extends ConsolePattern {};

    private MagistralaView magistralaView;
    private MagistralaDaoImpl magistrale;

    @BeforeEach
    void setUp() {
        MockVaadin.setup(new Routes().autoDiscoverViews("pl.signalbus"));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(ConsoleP.ID.toString(), "password"));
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
        verify(magistrale).findAll(ConsoleP.ID);
    }

    @Test
    void editorValidatesAndSaves() {
        AtomicInteger refreshes = new AtomicInteger();
        MagistralaEditorDialog dialog = new MagistralaEditorDialog(ConsoleP.ID,
                                                                   MagistralaP.REC_NULL,
                                                                   magistrale,
                                                                   refreshes::incrementAndGet);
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
        verify(magistrale).insert(ConsoleP.ID, "magistrala", null);
        assertEquals(1, refreshes.get());
    }

    @Test
    void editAndDeleteUseConsoleId() {
        AtomicInteger refreshes = new AtomicInteger();
        when(magistrale.delete(ConsoleP.ID, MagistralaP.ID_1)).thenReturn(true);
        MagistralaEditorDialog editor = new MagistralaEditorDialog(ConsoleP.ID,
                                                                   MagistralaP.REC_1,
                                                                   magistrale,
                                                                   refreshes::incrementAndGet);
        editor.open();
        TextField name = (TextField) ComponentUtil.streamDescendants(editor)
                .filter(TextField.class::isInstance).findFirst().orElseThrow();
        assertEquals(MagistralaP.REC_1.name(), name.getValue());
        name.setValue("nowa");
        _get(Button.class, spec -> spec.withPredicate(
                button -> button.getText().equals(Msg.get("action.console.magistrala.save")))).click();
        verify(magistrale).update(ConsoleP.ID,
                                  MagistralaP.REC_1.id(),
                                  "nowa",
                                  MagistralaP.REC_1.description());
        MagistralaDeletionDialog deletion = new MagistralaDeletionDialog(ConsoleP.ID,
                                                                         MagistralaP.REC_1,
                                                                         magistrale,
                                                                         refreshes::incrementAndGet);
        verify(magistrale, never()).delete(ConsoleP.ID, MagistralaP.ID_1);
        ComponentUtil.fireEvent(deletion, new ConfirmDialog.ConfirmEvent(deletion, true));
        verify(magistrale).delete(ConsoleP.ID, MagistralaP.ID_1);
        assertEquals(2, refreshes.get());
    }

    @Test
    void connectDialogValidatesAndaves() {
        when(magistrale.findAvailableVariables(ConsoleP.ID)).thenReturn(List.of(VariableP.REC_1));
        when(magistrale.connectVariable(ConsoleP.ID, MagistralaP.ID_1, VariableP.ID_1, MagistralaDaoImpl.Direction.input)).thenReturn(true);
        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(ConsoleP.ID, MagistralaP.REC_1, magistrale, refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog).filter(ComboBox.class::isInstance).map(ComboBox.class::cast).toList();
        Button save = _get(Button.class, spec -> spec.withPredicate(button -> button.getText().equals(Msg.get("action.save"))));
        save.click();
        assertTrue(fields.get(0).isInvalid());
        verify(magistrale, never()).connectVariable(any(), anyLong(), anyLong(), any());
        //noinspection unchecked
        fields.get(0).setValue(VariableP.REC_1);
        //noinspection unchecked
        fields.get(1).setValue(MagistralaDaoImpl.Direction.input);
        save.click();
        verify(magistrale).connectVariable(ConsoleP.ID, MagistralaP.ID_1, VariableP.ID_1, MagistralaDaoImpl.Direction.input);
        assertEquals(1, refreshes.get());
    }

    @Test
    void connectDialogRefreshesWhenVariableIsNoLongerAvailable() {
        //noinspection unchecked
        when(magistrale.findAvailableVariables(ConsoleP.ID)).thenReturn(List.of(VariableP.REC_1), List.of());

        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(ConsoleP.ID, new Magistrala(42L, "bus", null, ConsoleP.ID), magistrale, refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog).filter(ComboBox.class::isInstance).map(ComboBox.class::cast).toList();
        //noinspection unchecked
        fields.get(0).setValue(VariableP.REC_1);
        //noinspection unchecked
        fields.get(1).setValue(MagistralaDaoImpl.Direction.output);
        _get(Button.class, spec -> spec.withPredicate(button -> button.getText().equals(Msg.get("action.save")))).click();
        assertTrue(dialog.isOpened());
        assertTrue(fields.get(0).isEmpty());
        assertEquals(1, refreshes.get());
        verify(magistrale, times(2)).findAvailableVariables(ConsoleP.ID);
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaViewTest",
                "Usunąć ostatnią magistralę i sprawdzić wyczyszczenie listy powiązanych zmiennych.");
    }
}
