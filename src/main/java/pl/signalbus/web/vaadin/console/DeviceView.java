package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.data.provider.hierarchy.TreeData;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.DeviceDao;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;
import pl.signalbus.security.UserRole;
import pl.signalbus.service.VariableServiceImpl;

import java.util.List;
import java.util.UUID;

@Route(value = "device", layout = ConsoleContainerView.class)
@RolesAllowed(UserRole.CONSOLE)
public class DeviceView extends VerticalLayout implements ConsoleMenuProvider, HasDynamicTitle {

  private final DeviceDao devices;
  private final VariableServiceImpl variables;
  private final UUID consoleId;
  private final TreeGrid<Object> grid = new TreeGrid<>();

  public DeviceView(@Qualifier("DeviceDaoImpl") DeviceDao devices, VariableServiceImpl variables) {
    this.devices = devices;
    this.variables = variables;
    this.consoleId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
    setSpacing(true);
    setPadding(true);

    grid.setHeightFull();
    grid.addHierarchyColumn(item -> item instanceof Device deviceRecord ? deviceRecord.name() : ((Variable) item).name())
        .setHeader(Msg.get("console.device.name"))
        .setAutoWidth(true);
    grid.addColumn(item -> item instanceof Variable variable ? variable.type().toString() : "")
        .setHeader(Msg.get("console.variable.type"));
    grid.addColumn(item -> item instanceof Variable variable ? variable.direction() : "")
        .setHeader(Msg.get("console.variable.direction"));
    grid.addColumn(item -> item instanceof Device deviceRecord ? deviceRecord.description() : ((Variable) item).description())
        .setHeader(Msg.get("console.device.description"));
    grid.addComponentColumn(item -> item instanceof Device deviceRecord ? new HorizontalLayout(
        new Button(Msg.get("action.console.device.edit"), event -> openEditor(deviceRecord)),
        new Button(Msg.get("action.console.device.delete"), event -> confirmDeletion(deviceRecord)),
        new Button(Msg.get("action.console.variable.add"), event -> openVariableEditor(deviceRecord)))
        : new HorizontalLayout(
            new Button(Msg.get("action.console.variable.edit"), event -> openVariableEditor((Variable) item)),
            new Button(Msg.get("action.console.variable.delete"), event -> confirmVariableDeletion((Variable) item))))
        .setAutoWidth(true)
        .setFlexGrow(0);

    refreshGrid();
    setHeightFull();
    add(new H1(Msg.get("console.device.title")), grid);
  }

  @Override
  public String getPageTitle() {
    return Msg.get("navi.console.device");
  }

  @Override
  public MenuBar createMenuBar() {
    MenuBar menu = new MenuBar();
    menu.setWidthFull();
    menu.addItem(Msg.get("action.console.device.add"), event -> openEditor(null));
    return menu;
  }

  private void refreshGrid() {
    TreeData<Object> data = new TreeData<>();
    for (Device deviceRecord : devices.findForConsole(consoleId)) {
      data.addItem(null, deviceRecord);
      variables.findByDeviceId(deviceRecord.id())
          .forEach(variable -> data.addItem(deviceRecord, variable));
    }
    grid.setTreeData(data);
  }

  private void openVariableEditor(Device deviceRecord) {
    openVariableEditor(deviceRecord, null);
  }

  private void openVariableEditor(Variable variable) {
    openVariableEditor((Device) grid.getTreeData().getParent(variable), variable);
  }

  private void openVariableEditor(Device deviceRecord, Variable variable) {
    new VariableEditorDialog(deviceRecord, variable, variables, () -> refreshVariables(deviceRecord)).open();
  }

  private void refreshVariables(Device deviceRecord) {
    TreeData<Object> data = grid.getTreeData();
    List.copyOf(data.getChildren(deviceRecord)).forEach(data::removeItem);
    variables.findByDeviceId(deviceRecord.id()).forEach(variable -> data.addItem(deviceRecord, variable));
    grid.getDataProvider().refreshAll();
    grid.expand(deviceRecord);
  }

  private void confirmVariableDeletion(Variable variable) {
    Device deviceRecord = (Device) grid.getTreeData().getParent(variable);
    new VariableDeletionDialog(variable, variables, () -> refreshVariables(deviceRecord)).open();
  }

  private void openEditor(Device deviceRecord) {
    new DeviceEditorDialog(consoleId, deviceRecord, devices, this::refreshGrid).open();
  }

  private void confirmDeletion(Device deviceRecord) {
    new DeviceDeletionDialog(deviceRecord, devices, this::refreshGrid).open();
  }
}
