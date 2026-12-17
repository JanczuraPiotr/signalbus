package pl.templates.web;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.Msg;
import pl.templates.ThymeleafTestBase;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ThymeleafLoginTest extends ThymeleafTestBase {

    @BeforeEach
    void setUp() {
        beforeEach();
    }

    @Test
    void view_hp() {
        context.setVariable("param", Map.of());
        String html = templateEngine.process("web/login", context);
        Document doc = Jsoup.parse(html);

        assertEquals(Msg.get("login.title"), doc.select("main .apla form h1").text());
        assertTrue(doc.select("main .apla form p").isEmpty());
        assertEquals(Msg.get("login.submit"), doc.select("main .apla form button[type=submit]").text());
        assertEquals(1, doc.select("header nav a[href=/console-creator]").size());
    }

    @Test
    void adminLoginDoesNotOfferConsoleCreation() {
        context.setVariable("param", Map.of());
        context.setVariable("adminLogin", true);

        Document doc = Jsoup.parse(templateEngine.process("web/login", context));

        assertEquals(0, doc.select("header nav a[href=/console-creator]").size());
        assertEquals(1, doc.select("header nav a[href=/]").size());
    }

    @Test
    void view_with_error() {
        context.setVariable("param", Map.of("error", new String[]{"true"}));

        String html = templateEngine.process("web/login", context);
        Document doc = Jsoup.parse(html);

        assertEquals(Msg.get("login.title"), doc.select("main .apla form h1").text());
        assertEquals(Msg.get("login.error"), doc.select("main .apla form p").text());
        assertEquals(Msg.get("login.submit"), doc.select("main .apla form button[type=submit]").text());
    }

    @Test
    void view_with_logout() {
        context.setVariable("param", Map.of("logout", new String[]{"true"}));

        String html = templateEngine.process("web/login", context);
        Document doc = Jsoup.parse(html);

        assertEquals(Msg.get("login.title"), doc.select("main .apla form h1").text());
        assertEquals(Msg.get("login.logout"), doc.select("main .apla form p").text());
        assertEquals(Msg.get("login.submit"), doc.select("main .apla form button[type=submit]").text());
    }
    @Test
    void missingLoginTemplateTests() {
        new tool.Note() {}.todo("Uzupełnić testy formularza logowania",
                "Sprawdzić adres i metodę formularza, nazwy pól oraz obecność tokenu CSRF w kontekście webowym.",
                "Sprawdzić jednoczesne przekazanie parametrów error i logout.");
    }

    @Test
    void proponowaneTesty() {
        new tool.Note() {}.todo("Propozycja dla ThymeleafLoginTest",
                "Sprawdzić komunikat wyświetlany przy jednoczesnej obecności parametrów error i logout.");
    }
}
