package pattern;

import pl.signalbus.model.DeviceRecord;

import java.time.Instant;
import java.util.UUID;

public class DevicePattern extends Pattern {

    public static final UUID ID = java.util.UUID.fromString("72a51d70-5ee1-4c88-9ee8-a8b01195da12");
    public static final String NAME = "device name";
    public static final String DESCRIPTION = "device description";
    public static final Instant USED_AT = DEVICE__USED_AT;

    public static final DeviceRecord DEVICE = new DeviceRecord(ID, NAME, DESCRIPTION, ConsolePattern.ID, USED_AT);
}
