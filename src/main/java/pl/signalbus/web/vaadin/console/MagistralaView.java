package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import pl.signalbus.config.Msg;
import pl.signalbus.dao.MagistralaVariableDao;
import pl.signalbus.model.Magistrala;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.model.Variable;
import pl.signalbus.security.UserRole;

import java.util.UUID;
import java.util.stream.Collectors;



@Route(value = "magistrala", layout = ConsoleContainerView.class)
@RolesAllowed(UserRole.CONSOLE)
public class MagistralaView extends VerticalLayout implements ConsoleMenuProvider, HasDynamicTitle {

    private final MagistralaDao magistralaDao;
    private final MagistralaVariableDao magistralaVariableDao;
    private final UUID consoleId;
    private final Grid<Magistrala> grid = new Grid<>();

    public MagistralaView(@Qualifier("MagistralaDaoImpl") MagistralaDao magistralaDao,
                          MagistralaVariableDao magistralaVariableDao) {
        this.magistralaDao = magistralaDao;
        this.magistralaVariableDao = magistralaVariableDao;
        this.consoleId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
        setSpacing(true);
        setPadding(true);
        setHeightFull();

        grid.setHeightFull();
        grid.addColumn(Magistrala::name).setHeader(Msg.get("console.magistrala.name")).setAutoWidth(true);
        grid.addColumn(Magistrala::description).setHeader(Msg.get("console.magistrala.description"));
        grid.addColumn(magistrala -> magistralaDao.findVariables(magistrala.id()).stream()
                                                  .map(Variable::name).collect(Collectors.joining(", ")))
                .setHeader(Msg.get("console.magistrala.variables"));
        grid.addComponentColumn(magistrala -> new HorizontalLayout(
                new Button(Msg.get("action.console.magistrala.connect"), event -> openConnectDialog(magistrala)),
                new Button(Msg.get("action.console.magistrala.edit"), event -> openEditor(magistrala)),
                new Button(Msg.get("action.console.magistrala.delete"), event -> confirmDeletion(magistrala))))
                .setAutoWidth(true).setFlexGrow(0);
        refreshGrid();
        add(new H1(Msg.get("console.magistrala.title")), grid);
    }

    @Override
    public String getPageTitle() {
        return Msg.get("navi.console.magistrala");
    }

    @Override
    public MenuBar createMenuBar() {
        MenuBar menu = new MenuBar();
        menu.setWidthFull();
        menu.addItem(Msg.get("action.console.magistrala.add"), event -> openEditor(null));
        return menu;
    }

    private void refreshGrid() {
        grid.setItems(magistralaDao.findForConsole(consoleId));
    }

    private void openEditor(Magistrala magistrala) {
        new MagistralaEditorDialog(consoleId, magistrala, magistralaDao, this::refreshGrid).open();
    }

    private void openConnectDialog(Magistrala magistrala) {
        new MagistralaVariableDialog(consoleId, magistrala, magistralaDao, magistralaVariableDao, this::refreshGrid).open();
    }

    private void confirmDeletion(Magistrala magistrala) {
        new MagistralaDeletionDialog(consoleId, magistrala, magistralaDao, this::refreshGrid).open();
    }
}
