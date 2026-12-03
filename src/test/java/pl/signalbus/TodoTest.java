package pl.signalbus;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import pl.signalbus.config.Msg;
import tool.Note;

@Order(Integer.MAX_VALUE)
public class TodoTest implements Note {

    @Test
    public void generowanieKonsoli() {
        todo("Generowanie UUID dla konsoli",
             "Ograniczenie ilości tworzonych konsoli z tego samego IP",
             "Ograniczenie ilości tworzonych konsoli w jednostce czasu"
        );
    }

    @Test
    public void generowanieMagistrali() {
        todo("Utwórz generowanie UUID dla magistrali",
             "Ograniczenie ilości tworzonych magistrali w jednostce czasu",
             "Ograniczenie ilości tworzonych magistrali z tej samej konsoli"
             );
    }

    @Test
    public void przypisanieZmiennychDoMagistrali() {
        todo("Ograniczenie ilości zmiennych dla magistrali w jednostce czasu",
             "Ograniczenie ilości zmiennych dla magistrali w tej samej konsoli"
             );
    }

    @Test
    public void usuwaniePustejKonsoli() {
        todo("Automatyczne usuwanie pustej konsoli.",
             "Automatycznie można usunąć tylko konsolę, do której nie ma przypiętej magistrali",
             "Uwzględniany musi być czas od usunięcia ostatniej magistrali"
        );
    }

    @Test
    public void usuwaniaNieaktywnejMagistrali() {
        todo("Czas usuwania nieaktywnej magistrali 1 miesiąc?",
             "Uwzględniany musi być odczyt i zapis",
             "Nigdy nie utworzono dla niej zmiennych"
        );
    }

    @Test
    public void usuwanieNieaktywnegoUrzadzenia() {
        todo("Usuwanie nieaktywnego urządzenia",
             "Czas usuwania nieaktywnego urządzenia 1 miesiąc?",
             "Uwzględniany musi być odczyt i zapis"
        );
    }

    @Test
    public void rules_basic_000() {
        todo("rule basic.000", Msg.get("rules.basic.000"));
    }

    @Test
    public void rules_basic_001() {
        todo("rules.basic.001", Msg.get("rules.basic.001"));
    }

    @Test
    public void rules_basic_002() {
        todo("rules.basic.002", Msg.get("rules.basic.002"));
    }

    @Test
    public void rules_basic_003() {
        todo("rules.basic.003", Msg.get("rules.basic.003"));
    }

    @Test
    public void rules_console_001() {
        todo("rules.console.001", Msg.get("rules.console.001"));
    }

    @Test
    public void rules_console_002() {
        todo("rules.console.002", Msg.get("rules.console.002"));
    }

    @Test
    public void rules_console_003() {
        todo("rules.console.003", Msg.get("rules.console.003"));
    }

    @Test
    public void rules_console_004() {
        todo("rules.console.004", Msg.get("rules.console.004"));
    }

    @Test
    public void rules_console_creator_001() {
        todo("rules.console.creator.001", Msg.get("rules.console.creator.001"));
    }

    @Test
    public void rules_console_creator_002() {
        todo("rules.console.creator.002" ,Msg.get("rules.console.creator.002"));
    }

    @Test
    public void rules_console_creator_003() {
        todo("rules.console.creator.003", Msg.get("rules.console.creator.003"));
    }

    @Test
    public void rules_console_creator_004() {
        todo("rules.console.creator.004", Msg.get("rules.console.creator.004"));
    }

    @Test
    public void rules_console_creator_005() {
        todo("rules.console.creator.005", Msg.get("rules.console.creator.005"));
    }

    @Test
    public void rules_console_creator_006() {
        todo("rules.console.creator.006", Msg.get("rules.console.creator.006"));
    }

    @Test
    public void rules_magistrala_001() {
        todo("rules.magistrala.001", Msg.get("rules.magistrala.001"));
    }

    @Test
    public void rules_magistrala_002() {
        todo("rules.magistrala.002", Msg.get("rules.magistrala.002"));
    }

    @Test
    public void rules_magistrala_003() {
        todo("rules.magistrala.003", Msg.get("rules.magistrala.003"));
    }

    @Test
    public void rules_magistrala_004() {
        todo("rules.magistrala.004", Msg.get("rules.magistrala.004"));
    }

    @Test
    public void rules_magistrala_005() {
        todo("rules.magistrala.005", Msg.get("rules.magistrala.005"));
    }

    @Test
    public void rules_magistrala_006() {
        todo("rules.magistrala.006", Msg.get("rules.magistrala.006"));
    }

    @Test
    public void _20261120142217() {
        todo("navi.console.monitoring.device");
    }

    @Test
    public void _20261120142239() {
        todo("navi.console.monitoring.magistrala");
    }

    @Test
    public void _20261120142319() {
        todo("navi.console.monitoring.variable");
    }

    @Test
    public void _20261120160548() {
        todo("Formularz ustawień",
             "action.console.settings.save",
             "action.console.settings.cancel",
             "action.console.settings.export"
        );
    }

    @Test
    public void oddzielenieDanychKonsol() {
        todo("Przypisanie urządzeń i magistral do właściciela",
             "Powiązać urządzenia i magistrale z konsolą oraz ustalić migrację istniejących urządzeń",
             "Ograniczyć listy, odczyty i zmiany do danych zalogowanej konsoli, także przy bezpośrednim odwołaniu po identyfikatorze"
        );
    }

    @Test
    public void zarzadzanieDostepemUrzadzen() {
        todo("Osobne poświadczenia dla każdego urządzenia",
             "Umożliwić wydanie, wymianę i unieważnienie poświadczenia z poziomu konsoli",
             "Ograniczyć uprawnienia urządzenia do przypisanych mu zmiennych i dozwolonych operacji"
        );
    }

    @Test
    public void kontraktPublikowaniaPomiarow() {
        todo("Udokumentowane API publikowania wartości zmiennych",
             "Opisać format żądania, zakresy typów, jednostki i odpowiedzi na błędy walidacji",
             "Obsłużyć ponowienie po przerwanym połączeniu bez zapisywania tego samego pomiaru dwukrotnie"
        );
    }

    @Test
    public void historiaPomiarow() {
        todo("Historia wartości zmiennych",
             "Zapisywać czas pomiaru i czas przyjęcia danych oraz ustalić obsługę pomiarów odebranych z opóźnieniem",
             "Udostępnić wykres dla wybranego przedziału i ustalić okres przechowywania danych"
        );
    }

    @Test
    public void alarmyDlaPomiarow() {
        todo("Alarmy po przekroczeniu progu lub utracie aktualności pomiarów",
             "Umożliwić ustawienie progów i dopuszczalnego czasu od ostatniego pomiaru dla zmiennej",
             "Rejestrować początek i koniec alarmu oraz ograniczyć wielokrotne powiadomienia o tym samym zdarzeniu"
        );
    }

    @Test
    public void historiaZmianKonfiguracji() {
        todo("Historia zmian konfiguracji konsoli",
             "Zapisywać kto, kiedy i które pola zmienił w urządzeniu, magistrali lub definicji zmiennej",
             "Udostępnić filtrowanie historii w obrębie konsoli i ustalić okres przechowywania wpisów"
        );
    }

    @Test
    public void importKonfiguracjiKonsoli() {
        todo("Import wersjonowanej konfiguracji konsoli",
             "Pokazać podgląd zmian i konflikty nazw lub powiązań przed zatwierdzeniem",
             "Zastosować import atomowo i wyłączyć poświadczenia z formatu importu oraz eksportu"
        );
    }

    @Test
    public void diagnostykaPolaczeniaUrzadzenia() {
        todo("Diagnostyka komunikacji urządzenia w panelu konsoli",
             "Pokazać czas ostatniego kontaktu i ostatniego zaakceptowanego pomiaru",
             "Pokazać przyczynę odrzucenia ostatniego pomiaru oraz wskazać pole wymagające poprawy"
        );
    }

}
