package pl.signalbus.web.vaadin.console;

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
import pattern.VariablePattern;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.dao.MagistralaDaoImpl;
import pl.signalbus.dao.MagistralaVariableDao;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.VariableDirection;
import tool.Note;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Tag("console-view")
class MagistralaViewTest implements Note {
    private static class VARIABLE extends VariablePattern {}
    private static class MAGISTRALA extends MagistralaPattern {};
    private static class CONSOLE extends ConsolePattern {};

    private MagistralaView magistralaView;
    private MagistralaDao magistralaDao;
    private MagistralaVariableDao magistralaVariableDao;

    private final UI ui = new UI();

    @BeforeEach
    void setUp() {
        UI.setCurrent(ui);
        ui.getInternals().setSession(mock(com.vaadin.flow.server.VaadinSession.class));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(CONSOLE.ID.toString(), "password"));
        magistralaDao = mock(MagistralaDaoImpl.class);
        magistralaVariableDao = mock(MagistralaVariableDao.class);
        magistralaView = new MagistralaView(magistralaDao, magistralaVariableDao);
        ui.add(magistralaView);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
        UI.setCurrent(null);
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
        verify(magistralaDao).findForConsole(CONSOLE.ID);
    }

    @Test
    void editorValidatesAndSaves() {
        AtomicInteger refreshes = new AtomicInteger();
        MagistralaEditorDialog dialog = new MagistralaEditorDialog(CONSOLE.ID,
                                                                   MAGISTRALA.REC_NULL,
                                                                   magistralaDao,
                                                                   refreshes::incrementAndGet);
        dialog.open();
        TextField name = (TextField) ComponentUtil.streamDescendants(dialog)
                .filter(TextField.class::isInstance).findFirst().orElseThrow();
        Button save = DialogTestSupport.saveButton(dialog, "action.console.magistrala.save");
        name.setValue("  ");
        save.click();

        assertTrue(name.isInvalid());
        verify(magistralaDao, never()).insert(any(), any(), any());
        name.setValue(" magistrala ");
        save.click();
        verify(magistralaDao).insert(CONSOLE.ID, "magistrala", null);
        assertEquals(1, refreshes.get());
    }

    @Test
    void editUsesConsoleIdAndDeleteRequiresConfirmation() {
        AtomicInteger refreshes = new AtomicInteger();
        var updated = new Magistrala(MAGISTRALA.ID_1, "nowa", MAGISTRALA.REC_1.description(), CONSOLE.ID);
        when(magistralaDao.update(updated.id(), updated.name(), updated.description(), CONSOLE.ID)).thenReturn(updated);
        when(magistralaDao.delete(updated.id())).thenReturn(updated);
        MagistralaEditorDialog editor = new MagistralaEditorDialog(CONSOLE.ID,
                                                                   MAGISTRALA.REC_1,
                                                                   magistralaDao,
                                                                   refreshes::incrementAndGet);
        editor.open();
        TextField name = (TextField) ComponentUtil.streamDescendants(editor)
                .filter(TextField.class::isInstance).findFirst().orElseThrow();
        assertEquals(MAGISTRALA.REC_1.name(), name.getValue());
        name.setValue("nowa");
        DialogTestSupport.saveButton(editor, "action.console.magistrala.save").click();
        verify(magistralaDao).update(updated.id(), updated.name(), updated.description(), CONSOLE.ID);
        MagistralaDeletionDialog deletion = new MagistralaDeletionDialog(CONSOLE.ID,
                                                                         MAGISTRALA.REC_1,
                                                                         magistralaDao,
                                                                         refreshes::incrementAndGet);
        verify(magistralaDao, never()).delete(MAGISTRALA.REC_1.id());
        ComponentUtil.fireEvent(deletion, new ConfirmDialog.ConfirmEvent(deletion, true));
        verify(magistralaDao).delete(MAGISTRALA.REC_1.id());
        assertEquals(2, refreshes.get());
    }

    @Test
    void connectDialogValidatesAndaves() {
        when(magistralaDao.findAvailableVariables(CONSOLE.ID)).thenReturn(List.of(VARIABLE.REC_1));
        when(magistralaVariableDao.connectVariable(MAGISTRALA.ID_1, VARIABLE.ID_1)).thenReturn(true);
        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(CONSOLE.ID,
                                                  MAGISTRALA.REC_1,
                                                  magistralaDao,
                                                  magistralaVariableDao,
                                                  refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog)
                                  .filter(ComboBox.class::isInstance)
                                  .map(ComboBox.class::cast)
                                  .toList();
        Button save = DialogTestSupport.saveButton(dialog, "action.save");
        save.click();
        assertTrue(fields.get(0).isInvalid());
        verify(magistralaVariableDao, never()).connectVariable(anyLong(), anyLong());
        //noinspection unchecked
        fields.get(0).setValue(VARIABLE.REC_1);
        //noinspection unchecked
        fields.get(1).setValue(VariableDirection.input);
        save.click();
        verify(magistralaVariableDao).connectVariable(MAGISTRALA.ID_1, VARIABLE.ID_1);
        assertEquals(1, refreshes.get());
    }

    @Test
    void connectDialogRefreshesWhenVariableIsNoLongerAvailable() {
        //noinspection unchecked
        when(magistralaDao.findAvailableVariables(CONSOLE.ID)).thenReturn(List.of(VARIABLE.REC_1), List.of());

        AtomicInteger refreshes = new AtomicInteger();
        var dialog = new MagistralaVariableDialog(CONSOLE.ID,
                                                  MAGISTRALA.REC_2,
                                                  magistralaDao,
                                                  magistralaVariableDao,
                                                  refreshes::incrementAndGet);
        dialog.open();
        var fields = ComponentUtil.streamDescendants(dialog).filter(ComboBox.class::isInstance).map(ComboBox.class::cast).toList();
        //noinspection unchecked
        fields.get(0).setValue(VARIABLE.REC_1);
        //noinspection unchecked
        fields.get(1).setValue(VariableDirection.output);
        DialogTestSupport.saveButton(dialog, "action.save").click();
        assertTrue(dialog.isOpened());
        assertTrue(fields.get(0).isEmpty());
        assertEquals(1, refreshes.get());
        verify(magistralaDao, times(2)).findAvailableVariables(CONSOLE.ID);
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaViewTest",
                "Usunąć ostatnią magistralę i sprawdzić wyczyszczenie listy powiązanych zmiennych.");
    }
}
