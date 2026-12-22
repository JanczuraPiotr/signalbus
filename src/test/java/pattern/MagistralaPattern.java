package pattern;

import pl.signalbus.dto.MagistralaDTOVaadin;
import pl.signalbus.model.Magistrala;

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

    public static final Long ID_1 = 1L;
    public static final Long ID_2 = 2L;
    public static final Long ID_3 = 3L;

    public static final Magistrala REC_NULL = null;
    public static final Magistrala REC_1 = new Magistrala(ID_1, NAME_MAX, DESCRIPTION_MAX, ConsolePattern.ID);
    public static final Magistrala REC_2 = new Magistrala(ID_2, NAME_MIN, DESCRIPTION, ConsolePattern.ID);

    public static final UUID CONSOLE_ID_NULL = null;

    public static final UUID CONSOLE_ID_BLANK = UUID.fromString("00000000-0000-0000-0000-000000000000");

    public static final MagistralaDTOVaadin MAGISTRALA_DTO_EMPTY = new MagistralaDTOVaadin(NAME_NULL,
                                                                                           DESCRIPTION_NULL,
                                                                                           CONSOLE_ID_NULL);
    public static final MagistralaDTOVaadin MAGISTRALA_DTO_BLANK = new MagistralaDTOVaadin(NAME_BLANK,
                                                                                           DESCRIPTION_BLANK,
                                                                                           CONSOLE_ID_BLANK);
}
