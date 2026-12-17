package pl.signalbus.repository;

import org.jooq.DSLContext;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import pl.signalbus.dao.MagistralaDaoImpl;
import tool.Note;

@Tag("integration")
@Tag("repository")
@SpringBootTest
@ActiveProfiles("test")
class MagistralaVariableIntegrationTest implements Note {

//    private static final Table<?> DEVICE = table(name("device"));
//    private static final Table<?> VARIABLE = table(name("variable"));
//    private static final Table<?> MAGISTRALA_VARIABLE = table(name("magistrala_variable"));
//
//    private static final Field<UUID> UUID_ID = field(name("id"), UUID.class);
//    private static final Field<Long> ID = field(name("id"), Long.class);
//    private static final Field<String> PASSWORD = field(name("password"), String.class);
//    private static final Field<String> NAME = field(name("name"), String.class);
//    private static final Field<UUID> CONSOLE_ID = field(name("console_id"), UUID.class);
//    private static final Field<UUID> DEVICE_ID = field(name("device_id"), UUID.class);
//    private static final Field<Long> VARIABLE_ID = field(name("variable_id"), Long.class);
//    private static final Field<String> DIRECTION = field(name("direction"), String.class);

    @Autowired DSLContext dsl;
    @Autowired
    MagistralaDaoImpl repository;

    @Test
    void onlyFreeVariablesOfTheConsoleCanBeConnected() {
//        UUID console = dsl.insertInto(CONSOLE, PASSWORD).values("test").returning(UUID_ID).fetchOne().get(eUUID_ID);
//        UUID other = dsl.insertInto(CONSOLE, PASSWORD).values("test").returning(UUID_ID).fetchOne().get(UUID_ID);
//        try {
//            UUID device = dsl.insertInto(DEVICE, NAME, CONSOLE_ID).values("device", console).returning(UUID_ID).fetchOne().get(UUID_ID);
//            UUID foreignDevice = dsl.insertInto(DEVICE, NAME, CONSOLE_ID).values("foreign", other).returning(UUID_ID).fetchOne().get(UUID_ID);
//            long variable = dsl.insertInto(VARIABLE, NAME, DEVICE_ID, DIRECTION).values(val("v"), val(device), inline("input")).returning(ID).fetchOne().get(ID);
//            long foreign = dsl.insertInto(VARIABLE, NAME, DEVICE_ID, DIRECTION).values(val("v"), val(foreignDevice), inline("input")).returning(ID).fetchOne().get(ID);
//            long bus = dsl.insertInto(MagistralaDaoImpl.TABLE, NAME, CONSOLE_ID).values("bus", console).returning(ID).fetchOne().get(ID);
//            long foreignBus = dsl.insertInto(MagistralaDaoImpl.TABLE, NAME, CONSOLE_ID).values("bus", other).returning(ID).fetchOne().get(ID);
//
//            assertEquals(1, repository.findAvailableVariables(console).size());
//            assertFalse(repository.connectVariable(console, bus, foreign, MagistralaDaoImpl.Direction.input));
//            assertFalse(repository.connectVariable(console, foreignBus, variable, MagistralaDaoImpl.Direction.input));
//            assertTrue(repository.connectVariable(console, bus, variable, MagistralaDaoImpl.Direction.output));
//            assertFalse(repository.connectVariable(console, bus, variable, MagistralaDaoImpl.Direction.input));
//            assertTrue(repository.findAvailableVariables(console).isEmpty());
//            assertEquals(variable, repository.findVariables(console, bus).getFirst().id());
//            assertEquals("output", dsl.select(DIRECTION.cast(String.class)).from(MAGISTRALA_VARIABLE)
//                    .where(VARIABLE_ID.eq(variable)).fetchOne(0, String.class));
//        } finally {
//            dsl.deleteFrom(CONSOLE).where(UUID_ID.in(console, other)).execute();
//        }

        todo("AI");
    }


    @Test
    void _20261204170921() {
        todo("Przypisywanie zmiennych — testy integracyjne",
                "Sprawdzić oba kierunki, brak kierunku oraz nieistniejące identyfikatory i pustą listę.",
                "Sprawdzić mapowanie i sortowanie wielu zmiennych, izolację konsol i ponowną próbę przypisania do innej magistrali.",
                "Sprawdzić jednoczesne próby przypisania tej samej zmiennej oraz usuwanie powiązań przy usuwaniu zmiennej lub magistrali.");
    }

    @Test
    void proponowaneTesty() {
        todo("Propozycja dla MagistralaVariableIntegrationTest",
                "Odłączyć zmienną od magistrali i sprawdzić, czy ponownie pojawia się na liście wolnych zmiennych dokładnie raz.");
    }
}