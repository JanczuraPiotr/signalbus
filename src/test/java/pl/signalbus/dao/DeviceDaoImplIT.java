package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import pattern.ConsolePattern;
import pattern.DevicePattern;
import pl.signalbus.model.Device;
import tool.Note;
import tool.DBMock;
import tool.TestClock;
import tool.TestClockConfig;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static java.util.stream.Collectors.toMap;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@JooqTest
@Testcontainers
@Import({DeviceDaoImpl.class, TestClockConfig.class})
class DeviceDaoImplIT implements Note {

    private final ApplicationEventPublisher publisher = Mockito.mock(ApplicationEventPublisher.class);

    @ServiceConnection
    static PostgreSQLContainer db = DBMock.DB;

    @Autowired
    private DSLContext dsl;

    @Autowired
    private TestClock testClock;

    private DeviceDao deviceDao;

    @BeforeEach
    void setUp() {
        testClock.reset();
        DBMock.resetTables(dsl, DeviceDao.TABLE);

        dsl.execute("INSERT INTO console (id, password) VALUES (?, ?) ON CONFLICT (id) DO NOTHING",
                    ConsolePattern.ID, ConsolePattern.password);
        deviceDao = new DeviceDaoImpl(dsl, publisher);
    }

    @Test
    void columnTest() {
        var columns = dsl.fetch("""
                SELECT column_name, data_type FROM information_schema.columns
                WHERE table_schema = current_schema() AND table_name = 'device'
                """).stream().collect(toMap(
                        row -> row.get("column_name", String.class),
                        row -> row.get("data_type", String.class)));

        assertThat(columns)
                .containsEntry("id", "uuid")
                .containsEntry("name", "text")
                .containsEntry("description", "text")
                .containsEntry("console_id", "uuid")
                .containsEntry("used_at", "timestamp with time zone");
    }

    @Test
    void insertToDB() {
        Device PATTERN = DevicePattern.DEVICE;
        deviceDao.insert(ConsolePattern.ID, DevicePattern.NAME_MAX, DevicePattern.DESCRIPTION_MAX);

        var rows = dsl.fetch("SELECT id, name, description, console_id, used_at FROM device");
        assertThat(rows).hasSize(1);
        var row = rows.getFirst();
        assertThat(row.get("id", UUID.class)).isNotNull();
        assertThat(row.get("name", String.class)).isEqualTo(PATTERN.name());
        assertThat(row.get("description", String.class)).isEqualTo(PATTERN.description());
        assertThat(row.get("console_id", UUID.class)).isEqualTo(PATTERN.consoleId());
        assertThat(row.get("used_at")).isNull();
    }

    @Test
    void insert__wrong_consoleId() {
        assertThatThrownBy(
                () -> deviceDao.insert(ConsolePattern.ID_UNKNOWN, DevicePattern.NAME_MAX, DevicePattern.DESCRIPTION_MAX)
        ).isInstanceOf(DataIntegrityViolationException.class);
    }


    @Test
    void todo() {
        todo("DeviceDaoImpl — testy automatyczne",
                "Sprawdzić dodawanie urządzenia, mapowanie wszystkich pól oraz filtrowanie i sortowanie listy po nazwie i identyfikatorze.",
                "Sprawdzić aktualizację i usuwanie istniejącego urządzenia oraz wynik dla nieistniejącego identyfikatora lub innej konsoli.");
    }
}
