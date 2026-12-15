package tool;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.mockito.MockedStatic;
import pl.signalbus.config.Msg;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

public interface MsgMock {

    ThreadLocal<MockedStatic<Msg>> msgMock = new ThreadLocal<>();

    @BeforeAll
    static void setUpMsgMock() {
        MockedStatic<Msg> mock = mockStatic(Msg.class);
        mock.when(() -> Msg.get(anyString())).thenAnswer(inv -> inv.getArgument(0));
        mock.when(() -> Msg.get(anyString(), any(Object[].class))).thenAnswer(inv -> inv.getArgument(0));
        msgMock.set(mock);
    }

    @AfterAll
    static void tearDownMsgMock() {
        MockedStatic<Msg> mock = msgMock.get();
        if (mock != null) {
            mock.close();
            msgMock.remove();
        }
    }
}
