package pl.signalbus.web.vaadin.console;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.markdown.Markdown;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.Msg;

import java.util.Optional;

import tool.Note;

import static org.junit.jupiter.api.Assertions.*;

@Tag("console-view")
class ConsoleDashboardViewTest implements Note {

    private ConsoleDashboardView consoleDashboardView;

    @BeforeEach
    void setUp() {
        consoleDashboardView = new ConsoleDashboardView();
    }

    @Test
    void init_view_happyPath() {
        var navbar = consoleDashboardView.createMenuBar().getItems();
        assertNotNull(navbar);
        assertEquals(0, navbar.size());

        Optional<H1> title = consoleDashboardView.getChildren()
                                                 .filter(H1.class::isInstance)
                                                 .map(H1.class::cast)
                                                 .findFirst();

        assertTrue(title.isPresent(), "Widok powinien zawierać nagłówek H1");
        assertEquals(Msg.get("console.dashboard.title"), title.get().getText());

        Optional<Markdown> markdown = consoleDashboardView.getChildren()
                                                          .filter(Markdown.class::isInstance)
                                                          .map(Markdown.class::cast)
                                                          .findFirst();

        assertTrue(markdown.isPresent(), "Widok powinien zawierać komponent Markdown");
        assertEquals(Msg.get("console.readme"), markdown.get().getContent());

        assertEquals(2, consoleDashboardView.getChildren().toList().size());
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla ConsoleDashboardViewTest",
                "Sprawdzić, czy dwukrotne utworzenie menu pulpitu nie przenosi elementów z pierwszego menu.");
    }
}
