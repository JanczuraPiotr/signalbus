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
import org.springframework.security.core.context.SecurityContextHolder;
import pl.signalbus.config.Msg;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;
import pl.signalbus.repository.DeviceRepository;
import pl.signalbus.security.UserRole;
import pl.signalbus.service.VariableService;

import java.util.List;
import java.util.UUID;

@Route(value = "device", layout = ConsoleContainerView.class)
@RolesAllowed(UserRole.CONSOLE)
public class DeviceView extends VerticalLayout implements ConsoleMenuProvider, HasDynamicTitle {

  private final DeviceRepository devices;
  private final VariableService variables;
  private final UUID consoleId;
  private final TreeGrid<Object> grid = new TreeGrid<>();

  public DeviceView(DeviceRepository devices, VariableService variables) {
    this.devices = devices;
    this.variables = variables;
    this.consoleId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
    setSpacing(true);
    setPadding(true);

    grid.setHeightFull();
    grid.addHierarchyColumn(item -> item instanceof Device device ? device.name() : ((Variable) item).name())
        .setHeader(Msg.get("console.device.name"))
        .setAutoWidth(true);
    grid.addColumn(item -> item instanceof Variable variable ? variable.type()
        .toString() : "")
        .setHeader(Msg.get("console.variable.type"));
    grid.addColumn(item -> item instanceof Device device ? device.description() : ((Variable) item).description())
        .setHeader(Msg.get("console.device.description"));
    grid.addComponentColumn(item -> item instanceof Device device ? new HorizontalLayout(
        new Button(Msg.get("action.console.device.edit"), event -> openEditor(device)),
        new Button(Msg.get("action.console.device.delete"), event -> confirmDeletion(device)),
        new Button(Msg.get("action.console.variable.add"), event -> openVariableEditor(device)))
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
    for (Device device : devices.findAll(consoleId)) {
      data.addItem(null, device);
      variables.findByDeviceId(device.id())
          .forEach(variable -> data.addItem(device, variable));
    }
    grid.setTreeData(data);
  }

  private void openVariableEditor(Device device) {
    openVariableEditor(device, null);
  }

  private void openVariableEditor(Variable variable) {
    openVariableEditor((Device) grid.getTreeData().getParent(variable), variable);
  }

  private void openVariableEditor(Device device, Variable variable) {
    new VariableEditorDialog(device, variable, variables, () -> refreshVariables(device)).open();
  }

  private void refreshVariables(Device device) {
    TreeData<Object> data = grid.getTreeData();
    List.copyOf(data.getChildren(device)).forEach(data::removeItem);
    variables.findByDeviceId(device.id()).forEach(variable -> data.addItem(device, variable));
    grid.getDataProvider().refreshAll();
    grid.expand(device);
  }

  private void confirmVariableDeletion(Variable variable) {
    Device device = (Device) grid.getTreeData().getParent(variable);
    new VariableDeletionDialog(variable, variables, () -> refreshVariables(device)).open();
  }

  private void openEditor(Device device) {
    new DeviceEditorDialog(consoleId, device, devices, this::refreshGrid).open();
  }

  private void confirmDeletion(Device device) {
    new DeviceDeletionDialog(consoleId, device, devices, this::refreshGrid).open();
  }
}
