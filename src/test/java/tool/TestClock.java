package tool;

import org.mockito.Mockito;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class TestClock {

    private final Clock clock;

    public TestClock(Clock clock) {
        this.clock = clock;
    }

    public void lockOnTime(Instant moment) {
        Mockito.when(clock.instant()).thenReturn(moment);
        Mockito.when(clock.getZone()).thenReturn(ZoneId.systemDefault());
    }

    public void lockOnTime(LocalDateTime moment) {
        Instant fixedInstant = moment.atZone(ZoneId.systemDefault()).toInstant();
        lockOnTime(fixedInstant);
    }

    public void reset() {
        Mockito.reset(clock);
    }
}
