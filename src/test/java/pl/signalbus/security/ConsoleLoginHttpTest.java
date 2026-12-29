package pl.signalbus.security;

import org.jooq.DSLContext;
import org.jsoup.Jsoup;
import org.jsoup.nodes.FormElement;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import pl.signalbus.orm.OrmContext;

import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ActiveProfiles("test")
@MockitoBean(types = OrmContext.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ConsoleLoginHttpTest {
    @Test
    void consoleLoginOpensConsole(@LocalServerPort int port, @Autowired DSLContext db,
                                 @Autowired PasswordEncoder encoder) throws Exception {
        var id = UUID.randomUUID();
        db.execute("insert into console (id, password) values (?, ?)", id, encoder.encode("test-secret"));
        var console = URI.create("http://localhost:" + port + "/app/console");
        try (var client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL)).build()) {
            var html = HttpResponse.BodyHandlers.ofString();
            var page = client.send(HttpRequest.newBuilder(console).GET().build(), html);
            assertEquals("/login", page.uri().getPath());
            var rejected = submit(client, page, id, "incorrect");
            assertEquals(console.resolve("/login?error"), rejected.uri());
            assertEquals(1, Jsoup.parse(rejected.body()).select("form [role=alert]").size());
            var result = submit(client, rejected, id, "test-secret");
            assertEquals(console, result.uri());
            assertEquals(200, result.statusCode());
        } finally {
            db.execute("delete from console where id = ?", id);
        }
    }

    private HttpResponse<String> submit(HttpClient client, HttpResponse<String> page, UUID id,
                                        String password) throws Exception {
        var form = (FormElement) Jsoup.parse(page.body()).selectFirst("form");
        form.select("input[name=username]").val(id.toString());
        form.select("input[name=password]").val(password);
        var data = form.formData().stream()
                .map(field -> URLEncoder.encode(field.key(), StandardCharsets.UTF_8) + "="
                        + URLEncoder.encode(field.value(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
        return client.send(HttpRequest.newBuilder(page.uri().resolve(form.attr("action")))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(data)).build(), HttpResponse.BodyHandlers.ofString());
    }
}
