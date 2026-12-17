package pl.signalbus.web.vaadin.console;

import com.github.mvysny.kaributesting.v10.MockVaadin;
import com.github.mvysny.kaributesting.v10.Routes;
import com.vaadin.flow.component.UI;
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
import pattern.ConsolePattern;
import pattern.DevicePattern;
import pattern.Pattern;
import pattern.SignalbusPropertiesPattern;
import pattern.VariablePattern;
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
import static com.github.mvysny.kaributesting.v10.LocatorJ._get;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;

@Tag("console-view")
public class DeviceRecordViewTest implements Note {
    private static class PropPattern extends SignalbusPropertiesPattern { }

    private DeviceView deviceView;
    private VariableServiceImpl variables;
    private DeviceDaoImpl devices;
    private final UUID consoleId = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        MockVaadin.setup(new Routes().autoDiscoverViews("pl.signalbus"));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(consoleId.toString(), "password"));

        variables = mock(VariableServiceImpl.class);
        when(variables.limits()).thenReturn(PropPattern.VARIABLE);
        devices = mock(DeviceDaoImpl.class);
        deviceView = new DeviceView(devices, variables);
        UI.getCurrent().add(deviceView);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
        MockVaadin.tearDown();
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
        todo("AI");
    }

    @Test
    void variableDetailsAndEditor() throws Exception {

        Variable variable  =new Variable(1,
                                         VariableType._int16_,
                                         VariableDirection.input,
                                         VariablePattern.NAME_MIN,
                                         null,
                                         DevicePattern.ID,
                                         Pattern.MOMENT_ANY);
        Variable existing = new Variable(2,
                                         VariableType._int16_,
                                         VariableDirection.input,
                                         VariablePattern.NAME_MIN,
                                         null,
                                         DevicePattern.ID,
                                         Pattern.MOMENT_ANY);

        when(devices.findAll(consoleId)).thenReturn(List.of(DevicePattern.DEVICE));
        when(variables.findByDeviceId(DevicePattern.ID)).thenReturn(List.of(existing), List.of(existing, variable));

        deviceView = new DeviceView(devices, variables);
        UI.getCurrent().add(deviceView);
        TreeGrid<?> grid = (TreeGrid<?>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        assertEquals(List.of(DevicePattern.DEVICE), grid.getTreeData().getRootItems());
        assertTrue(grid.getTreeData().getChildren(null).contains(DevicePattern.DEVICE));
        var method = DeviceView.class.getDeclaredMethod("openVariableEditor", Device.class);
        method.setAccessible(true);
        method.invoke(deviceView, DevicePattern.DEVICE);
        verify(variables).findByDeviceId(DevicePattern.ID);

        Dialog dialog = _get(Dialog.class);
        FormLayout form = (FormLayout) dialog.getChildren().findFirst().orElseThrow();
        assertFalse(_get(form, TextField.class).isReadOnly());
        assertFalse(_get(form, ComboBox.class).isReadOnly());
        assertFalse(_get(form, TextArea.class).isReadOnly());
        TextField name = (TextField) form.getChildren().filter(TextField.class::isInstance).findFirst().orElseThrow();
        Button save = _get(Button.class, spec -> spec.withPredicate(
                button -> button.getText().equals(Msg.get("action.console.device.save"))));
        ComboBox<?> type = _get(form, ComboBox.class);
        TextArea description = _get(form, TextArea.class);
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
        verify(variables).add(DevicePattern.ID, VariableType.DEFAULT, VariableDirection.input, "temp", null);
        verify(variables, org.mockito.Mockito.times(2)).findByDeviceId(DevicePattern.ID);
        assertEquals(List.of(existing, variable), ((TreeGrid<Object>) grid).getTreeData().getChildren(DevicePattern.DEVICE));
        assertTrue(((TreeGrid<Object>) grid).isExpanded(DevicePattern.DEVICE));

        todo("AI");
    }

    @Test
    void editVariableAndRefreshBranch() throws Exception {
        Device deviceRecord = new Device(ConsolePattern.ID, "Urządzenie", null, consoleId, Pattern.MOMENT_ANY);
        Variable variable = new Variable(1, VariableType._int16_, VariableDirection.output, "temperatura", "opis", deviceRecord.id(), Pattern.MOMENT_ANY);
        Variable updated = new Variable(1, VariableType._int16_, VariableDirection.input, "nowa", "opis", deviceRecord.id(), Pattern.MOMENT_ANY);
        when(devices.findAll(consoleId)).thenReturn(List.of(deviceRecord));
        when(variables.findByDeviceId(deviceRecord.id())).thenReturn(List.of(variable), List.of(updated));
        when(variables.update(1, VariableType._int16_, VariableDirection.input, "nowa", "opis")).thenReturn(true);
        deviceView = new DeviceView(devices, variables);
        UI.getCurrent().add(deviceView);
        TreeGrid<Object> grid = (TreeGrid<Object>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        var method = DeviceView.class.getDeclaredMethod("openVariableEditor", Variable.class);
        method.setAccessible(true);
        method.invoke(deviceView, variable);
        Dialog dialog = _get(Dialog.class);
        FormLayout form = (FormLayout) dialog.getChildren().findFirst().orElseThrow();
        assertFalse(_get(form, TextField.class).isReadOnly());
        assertFalse(_get(form, ComboBox.class).isReadOnly());
        var direction = (RadioButtonGroup<VariableDirection>) _get(form, RadioButtonGroup.class);
        assertEquals(VariableDirection.output, direction.getValue());
        direction.setValue(VariableDirection.input);
        assertFalse(_get(form, TextArea.class).isReadOnly());
        TextField name = (TextField) form.getChildren().filter(TextField.class::isInstance).findFirst().orElseThrow();
        assertEquals("temperatura", name.getValue());
        Button save = _get(Button.class, spec -> spec.withPredicate(button -> button.getText().equals(Msg.get("action.console.device.save"))));
        name.setValue(" ");
        save.click();
        assertTrue(name.isInvalid());
        verify(variables, never()).update(1, VariableType._int16_, VariableDirection.input, "", "opis");
        name.setValue("nowa");
        save.click();
        verify(variables).update(1, VariableType._int16_, VariableDirection.input, "nowa", "opis");
        assertEquals(List.of(updated), grid.getTreeData().getChildren(deviceRecord));
        assertTrue(grid.isExpanded(deviceRecord));
        todo("AI");
    }

    @Test
    void deleteVariableAfterConfirmation() throws Exception {
        Device deviceRecord = new Device(ConsolePattern.ID, "Urządzenie", null, consoleId, Pattern.MOMENT_ANY);
        Variable variable = new Variable(1, VariableType._int16_, VariableDirection.input, "temperatura", null, deviceRecord.id(), Pattern.MOMENT_ANY);
        when(devices.findAll(consoleId)).thenReturn(List.of(deviceRecord));
        when(variables.findByDeviceId(deviceRecord.id())).thenReturn(List.of(variable), List.of());
        when(variables.delete(1)).thenReturn(true);
        deviceView = new DeviceView(devices, variables);
        UI.getCurrent().add(deviceView);
        TreeGrid<Object> grid = (TreeGrid<Object>) deviceView.getChildren().filter(TreeGrid.class::isInstance).findFirst().orElseThrow();
        var method = DeviceView.class.getDeclaredMethod("confirmVariableDeletion", Variable.class);
        method.setAccessible(true);
        method.invoke(deviceView, variable);
        verify(variables, never()).delete(1);
        ConfirmDialog dialog = _get(ConfirmDialog.class);
        ComponentUtil.fireEvent(dialog, new ConfirmDialog.ConfirmEvent(dialog, true));
        verify(variables).delete(1);
        assertTrue(grid.getTreeData().getChildren(deviceRecord).isEmpty());
        assertEquals(List.of(deviceRecord), grid.getTreeData().getRootItems());
        todo("AI");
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
