package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.function.DeploymentConfiguration;
import com.vaadin.flow.router.RouteConfiguration;
import com.vaadin.flow.router.Router;
import com.vaadin.flow.server.VaadinContext;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.server.startup.ApplicationRouteRegistry;
import org.junit.jupiter.api.AfterEach;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.spring.security.AuthenticationContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import tool.Note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@Tag("console-view")
public class ConsoleContainerViewTest implements Note {

    private AuthenticationContext authenticationContext;

    @BeforeEach
    void setUp() {
        var registry = new ApplicationRouteRegistry(mock(VaadinContext.class)) {};
        var routes = RouteConfiguration.forRegistry(registry);
        routes.setAnnotatedRoute(ConsoleDashboardView.class);
        routes.setAnnotatedRoute(MonitoringView.class);
        routes.setAnnotatedRoute(DeviceView.class);
        routes.setAnnotatedRoute(MagistralaView.class);
        routes.setAnnotatedRoute(SettingsView.class);
        var service = mock(VaadinService.class);
        when(service.getDeploymentConfiguration()).thenReturn(mock(DeploymentConfiguration.class));
        when(service.getRouter()).thenReturn(new Router(registry));
        VaadinService.setCurrent(service);
        authenticationContext = mock(AuthenticationContext.class);
        when(authenticationContext.isAuthenticated()).thenReturn(true);
    }

    @AfterEach
    void tearDown() {
        VaadinService.setCurrent(null);
    }

    @Test
    void init_happyPath() {

        // WHEN: Tworzymy widok
        ConsoleContainerView consoleContainerView = new ConsoleContainerView(authenticationContext);

        // THEN 1: Weryfikacja paska górnego (slot="navbar")
        List<Component> navbarComponents = consoleContainerView.getChildren()
                                                               .filter(c -> "navbar".equals(c.getElement().getAttribute("slot")))
                                                               .toList();

        assertEquals(3, navbarComponents.size(), "Navbar zalogowanego użytkownika powinien mieć 3 elementy");
        assertInstanceOf(DrawerToggle.class, navbarComponents.get(0));

        Component title = navbarComponents.get(1);
        assertFalse(title.getElement().getText().isBlank());
        assertEquals("0", title.getElement().getStyle().get("margin"));

        Component viewMenu = navbarComponents.get(2);
        assertEquals("1", viewMenu.getElement().getStyle().get("flex"));
        assertEquals("0", viewMenu.getElement().getStyle().get("min-width"));

        assertEquals(1, viewMenu.getChildren().toList().size());

        // THEN 2: Weryfikacja panelu bocznego (slot="drawer") i zagnieżdżenia Scroller -> SideNav
        List<Component> drawerComponents = consoleContainerView.getChildren()
                                                               .filter(c -> "drawer".equals(c.getElement().getAttribute("slot")))
                                                               .toList();

        assertEquals(1, drawerComponents.size(), "Drawer powinien zawierać dokładnie 1 kontener");
        Scroller scroller = assertInstanceOf(Scroller.class, drawerComponents.get(0));
        assertEquals(Scroller.ScrollDirection.VERTICAL, scroller.getScrollDirection());

        SideNav sideNav = assertInstanceOf(SideNav.class, scroller.getContent(),
                                           "Wewnątrz Scrollera musi być zagnieżdżony SideNav");
        assertFalse(sideNav.getItems().isEmpty(), "SideNav powinien zawierać pozycje menu");

        assertEquals(4, consoleContainerView.getChildren().toList().size());
    }

    @Test
    void todo() {
        todo("ConsoleContainerView — testy jednostkowe",
                "Sprawdzić podmianę menu po zmianie widoku oraz usunięcie poprzedniego menu.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleContainerViewTest",
                "Dwukrotnie podmienić zawartość kontenera i sprawdzić odłączenie poprzedniego widoku.");
    }
}
