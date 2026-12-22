package pattern;

import pl.signalbus.dto.DeviceDTOVaadin;
import pl.signalbus.model.Device;

import java.time.Instant;
import java.util.UUID;

public class DevicePattern extends Pattern {

    public static final int NAME_LENGTH_MIN = DEVICE_NAME_LENGTH_MIN;
    public static final int NAME_LENGTH_MAX = DEVICE_NAME_LENGTH_MAX;
    public static final int NAME_LENGTH_BELOW_MIN = NAME_LENGTH_MIN - 1;
    public static final int NAME_LENGTH_ABOVE_MAX = NAME_LENGTH_MAX + 1;

    public static final int DESCRIPTION_LENGTH = 3;
    public static final int DESCRIPTION_LENGTH_MAX = DEVICE_DESCRIPTION_LENGTH_MAX;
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

    public static final UUID ID = java.util.UUID.fromString("72a51d70-5ee1-4c88-9ee8-a8b01195da12");
    public static final UUID ID_2 = java.util.UUID.fromString("a41e9d72-8c30-4f1b-b65a-92e4d81c3705");
    public static final Instant USED_AT = DEVICE__USED_AT;
    public static final Instant USED_AT_2 = DEVICE_2__USED_AT;

    public static final Device DEVICE = new Device(ID, NAME_MAX, DESCRIPTION_MAX, ConsolePattern.ID, USED_AT);
    public static final Device DEVICE_2 = new Device(ID_2, NAME_MIN, DESCRIPTION, ConsolePattern.ID, USED_AT);

    public static final UUID ID_NULL = null;
    public static final Instant INSTANT_NULL = null;

    public static final UUID ID_BLANK = UUID.fromString("00000000-0000-0000-0000-000000000000");
    public static final Instant INSTANT_BLANK = null;

    public static final DeviceDTOVaadin DEVICE_DTO_EMPTY = new DeviceDTOVaadin(NAME_NULL,
                                                                               DESCRIPTION_NULL,
                                                                               ID_NULL);
    public static final DeviceDTOVaadin DEVICE_DTO_BLANK = new DeviceDTOVaadin(NAME_BLANK,
                                                                               DESCRIPTION_BLANK,
                                                                               ID_BLANK);
}
