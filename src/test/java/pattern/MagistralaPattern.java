package pattern;

import pl.signalbus.dto.DeviceDTOVaadin;
import pl.signalbus.dto.MagistralaDTOVaadin;
import pl.signalbus.model.Device;
import pl.signalbus.model.Magistrala;

import java.time.Instant;
import java.util.UUID;

public class MagistralaPattern extends Pattern {

    public static final int NAME_LENGTH_MIN = MAGISTRALA_NAME_LENGTH_MIN;
    public static final int NAME_LENGTH_MAX = MAGISTRALA_NAME_LENGTH_MAX;
    public static final int NAME_LENGTH_BELOW_MIN = NAME_LENGTH_MIN - 1;
    public static final int NAME_LENGTH_ABOVE_MAX = NAME_LENGTH_MAX + 1;

    public static final int DESCRIPTION_LENGTH = 3;
    public static final int DESCRIPTION_LENGTH_MAX = MAGISTRALA_DESCRIPTION_LENGTH_MAX;
    public static final int DESCRIPTION_LENGTH_BELOW_MAX = DESCRIPTION_LENGTH_MAX - 1;
    public static final int DESCRIPTION_LENGTH_ABOVE_MAX = DESCRIPTION_LENGTH_MAX + 1;

    public static final String NAME_NULL = null;
    public static final String NAME_BLANK = " ".repeat(NAME_LENGTH_MIN);
    public static final String NAME_BELOW_MIN = "x".repeat(NAME_LENGTH_BELOW_MIN);
    public static final String NAME_MIN = "x".repeat(NAME_LENGTH_MIN);
    public static final String NAME_MAX = "x".repeat(NAME_LENGTH_MAX);
    public static final String NAME_ABOVE_MAX = "x".repeat(NAME_LENGTH_ABOVE_MAX);

    public static final String DESCRIPTION_NULL = null;
    public static final String DESCRIPTION_BLANK = " ".repeat(DESCRIPTION_LENGTH_BELOW_MAX);
    public static final String DESCRIPTION = "x".repeat(DESCRIPTION_LENGTH);
    public static final String DESCRIPTION_MAX = "x".repeat(DESCRIPTION_LENGTH_MAX);
    public static final String DESCRIPTION_ABOVE_MAX = "x".repeat(DESCRIPTION_LENGTH_ABOVE_MAX);

    public static final Long ID = 1L;
    public static final UUID CONSOLE_ID = UUID.fromString("1");

    public static final Magistrala MAGISTRALA = new Magistrala(ID, NAME_MAX, DESCRIPTION_MAX, ConsolePattern.ID);

    public static final Long ID_NULL = null;
    public static final Instant INSTANT_NULL = null;
    public static final UUID CONSOLE_ID_NULL = null;


    public static final Long ID_BLANK = 0L;
    public static final Instant INSTANT_BLANK = null;
    public static final UUID CONSOLE_ID_BLANK = UUID.fromString("00000000-0000-0000-0000-000000000000");

    public static final MagistralaDTOVaadin MAGISTRALA_DTO_EMPTY = new MagistralaDTOVaadin(NAME_NULL,
                                                                                           DESCRIPTION_NULL,
                                                                                           CONSOLE_ID_NULL);
    public static final MagistralaDTOVaadin MAGISTRALA_DTO_BLANK = new MagistralaDTOVaadin(NAME_BLANK,
                                                                                           DESCRIPTION_BLANK,
                                                                                           CONSOLE_ID_BLANK);
}
