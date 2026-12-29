package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import pattern.Pattern;
import pattern.SignalbusPropertiesPattern;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.DeviceDaoImpl;
import pl.signalbus.model.Device;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;
import pl.signalbus.model.Variable;
import pl.signalbus.service.VariableServiceImpl;

import java.util.Optional;
import java.util.List;
import java.util.UUID;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;

@Tag("console-view")
public class DeviceRecordViewTest implements Note {
    private static class PropPattern extends SignalbusPropertiesPattern { }
    private static class DEVICE extends pattern.DevicePattern {}
    private static class VARIABLE extends pattern.VariablePattern { }

    private DeviceView deviceView;
    private final UI ui = new UI();
    private VariableServiceImpl variables;
    private DeviceDaoImpl devices;
    private final UUID consoleId = UUID.randomUUID();

    private static <T extends Component> T child(Component parent, Class<T> type) {
        var matches = parent.getChildren().filter(type::isInstance).map(type::cast).toList();
        assertEquals(1, matches.size(), type.getSimpleName());
        return matches.getFirst();
    }

    private <T extends Component> T openedDialog(Class<T> type) {
        ui.getInternals().getStateTree().runExecutionsBeforeClientResponse();
        return child(ui, type);
    }

    @BeforeEach
    void setUp() {
        UI.setCurrent(ui);
        ui.getInternals().setSession(mock(VaadinSession.class));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(consoleId.toString(), "password"));

        variables = mock(VariableServiceImpl.class);
        when(variables.limits()).thenReturn(PropPattern.VARIABLE);
        devices = mock(DeviceDaoImpl.class);
        deviceView = new DeviceView(devices, variables);
        ui.add(deviceView);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
        UI.setCurrent(null);
    }

    @Test
    public void init_happyPath() {
        var navbar = deviceView.createMenuBar().getItems();
        assertNotNull(navbar);
        assertEquals(1, navbar.size());
        assertEquals(Msg.get("action.console.device.add"), navbar.getFirst().getText());

        Optional<H1> title = deviceView.getChildren()
                                                 .filter(H1.class::isInstance)
                                                 .map(H1.class::cast)
                                                 .findFirst();
        assertTrue(title.isPresent(), "Widok powinien zawierać nagłówek H1");
        assertEquals(Msg.get("console.device.title"), title.get().getText());

        assertTrue(deviceView.getChildren().anyMatch(Grid.class::isInstance));
    }

    @Test
    void variableDetailsAndEditor() throws Exception {

        Variable variable  =new Variable(1,
                                         VariableType._int16_,
                                         VariableDirection.input,
                                         VARIABLE.NAME_MIN,
                                         null,
                                         DEVICE.ID,
                                         Pattern.MOMENT_ANY);
        Variable existing = new Variable(2,
                                         VariableType._int16_,
                                         VariableDirection.input,
                                         VARIABLE.NAME_MIN,
                                         null,
                                         DEVICE.ID,
                                         Pattern.MOMENT_ANY);

        when(devices.findForConsole(consoleId)).thenReturn(List.of(DEVICE.DEVICE));
        when(variables.findByDeviceId(DEVICE.ID)).thenReturn(List.of(existing), List.of(existing, variable));

        deviceView = new DeviceView(devices, variables);
        ui.add(deviceView);
        TreeGrid<?> grid = (TreeGrid<?>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        assertEquals(List.of(DEVICE.DEVICE), grid.getTreeData().getRootItems());
        assertTrue(grid.getTreeData().getChildren(null).contains(DEVICE.DEVICE));
        var method = DeviceView.class.getDeclaredMethod("openVariableEditor", Device.class);
        method.setAccessible(true);
        method.invoke(deviceView, DEVICE.DEVICE);
        verify(variables).findByDeviceId(DEVICE.ID);

        Dialog dialog = openedDialog(Dialog.class);
        FormLayout form = (FormLayout) dialog.getChildren().findFirst().orElseThrow();
        assertFalse(child(form, TextField.class).isReadOnly());
        assertFalse(child(form, ComboBox.class).isReadOnly());
        assertFalse(child(form, TextArea.class).isReadOnly());
        TextField name = (TextField) form.getChildren().filter(TextField.class::isInstance).findFirst().orElseThrow();
        Button save = DialogTestSupport.saveButton(dialog, "action.console.device.save");
        ComboBox<?> type = child(form, ComboBox.class);
        TextArea description = child(form, TextArea.class);
        assertEquals(VariableType.DEFAULT, type.getValue());

        type.clear();
        name.setValue(" ");
        description.setValue("a".repeat(PropPattern.VARIABLE.maxDescriptionLength() + 1));
        save.click();
        assertTrue(name.isInvalid());
        assertTrue(type.isInvalid());
        assertTrue(description.isInvalid());
        assertTrue(dialog.isOpened());
        verify(variables, never()).add(any(), any(), any(), any(), any());

        name.setValue("a".repeat(PropPattern.VARIABLE.maxNameLength() + 1));
        save.click();
        assertTrue(name.isInvalid());
        verify(variables, never()).add(any(), any(), any(), any(), any());

        @SuppressWarnings("unchecked")
        ComboBox<VariableType> variableType = ((ComboBox<VariableType>) type);
        variableType.setValue(VariableType.DEFAULT);
        description.clear();
        name.setValue("temp");
        save.click();
        verify(variables).add(DEVICE.ID, VariableType.DEFAULT, VariableDirection.input, "temp", null);
        verify(variables, org.mockito.Mockito.times(2)).findByDeviceId(DEVICE.ID);
        assertEquals(List.of(existing, variable), ((TreeGrid<Object>) grid).getTreeData().getChildren(DEVICE.DEVICE));
        assertTrue(((TreeGrid<Object>) grid).isExpanded(DEVICE.DEVICE));

        todo("AI");
    }

    @Test
    void editVariableAndRefreshBranch() throws Exception {
        Device deviceRecord = DEVICE.DEVICE;
        Variable variable = VARIABLE.REC_1;
        Variable updated = new Variable(variable.id(),
                                        variable.type(),
                                        VARIABLE.REC_2.direction(),
                                        VARIABLE.NAME_MAX,
                                        VARIABLE.DESCRIPTION,
                                        deviceRecord.id(),
                                        variable.usedAt());

        when(devices.findForConsole(consoleId)).thenReturn(List.of(deviceRecord));
        when(variables.findByDeviceId(deviceRecord.id())).thenReturn(List.of(variable), List.of(updated));
        when(variables.update(updated.id(), updated.type(), updated.direction(), updated.name(), updated.description())).thenReturn(updated);

        deviceView = new DeviceView(devices, variables);
        ui.add(deviceView);
        TreeGrid<Object> grid = (TreeGrid<Object>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        var method = DeviceView.class.getDeclaredMethod("openVariableEditor", Variable.class);
        method.setAccessible(true);
        method.invoke(deviceView, variable);
        Dialog dialog = openedDialog(Dialog.class);
        FormLayout form = (FormLayout) dialog.getChildren().findFirst().orElseThrow();
        assertFalse(child(form, TextField.class).isReadOnly());
        assertFalse(child(form, ComboBox.class).isReadOnly());
        var direction = (RadioButtonGroup<VariableDirection>) child(form, RadioButtonGroup.class);
        assertEquals(variable.direction(), direction.getValue());
        direction.setValue(updated.direction());
        TextArea description = child(form, TextArea.class);
        assertFalse(description.isReadOnly());
        description.setValue(updated.description());
        TextField name = (TextField) form.getChildren().filter(TextField.class::isInstance).findFirst().orElseThrow();
        assertEquals(variable.name(), name.getValue());
        Button save = DialogTestSupport.saveButton(dialog, "action.console.device.save");
        name.setValue(VARIABLE.NAME_BLANK);
        save.click();
        assertTrue(name.isInvalid());
        verify(variables, never()).update(anyLong(), any(), any(), any(), any());

        name.setValue(updated.name());
        save.click();

        verify(variables).update(updated.id(), updated.type(), updated.direction(), updated.name(), updated.description());
        assertEquals(List.of(updated), grid.getTreeData().getChildren(deviceRecord));
        assertTrue(grid.isExpanded(deviceRecord));

    }

    @Test
    void deleteVariableAfterConfirmation() throws Exception {
        Device deviceRecord = DEVICE.DEVICE;
        Variable variable = VARIABLE.REC_1;
        when(devices.findForConsole(consoleId)).thenReturn(List.of(deviceRecord));
        when(variables.findByDeviceId(deviceRecord.id())).thenReturn(List.of(variable), List.of());
        when(variables.delete(variable.id())).thenReturn(variable);
        deviceView = new DeviceView(devices, variables);
        ui.add(deviceView);
        TreeGrid<Object> grid = (TreeGrid<Object>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        var method = DeviceView.class.getDeclaredMethod("confirmVariableDeletion", Variable.class);
        method.setAccessible(true);
        method.invoke(deviceView, variable);
        assertEquals(List.of(variable), grid.getTreeData().getChildren(deviceRecord));
        verify(variables, never()).delete(variable.id());
        ConfirmDialog dialog = openedDialog(ConfirmDialog.class);
        ComponentUtil.fireEvent(dialog, new ConfirmDialog.ConfirmEvent(dialog, true));
        verify(variables).delete(variable.id());
        assertTrue(grid.getTreeData().getChildren(deviceRecord).isEmpty());
        assertEquals(List.of(deviceRecord), grid.getTreeData().getRootItems());
    }

    @Test
    void todo() {
        todo("DeviceView — testy jednostkowe",
                "Sprawdzić anulowanie usuwania urządzenia i zachowanie drzewa po nieudanej aktualizacji.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla DeviceRecordViewTest",
                "Usunąć ostatnią zmienną i sprawdzić wyczyszczenie zaznaczenia oraz szczegółów.");
    }
}
