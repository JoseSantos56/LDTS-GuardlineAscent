package com.guardlineascent.model;

import com.guardlineascent.model.Battlefield.Battlefield;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class PauseTest {

    @Test
    public void pauseInitialStateTest() {
        Battlefield battlefieldMock = mock(Battlefield.class);
        long initialTime = 12345L;

        Pause pause = new Pause(battlefieldMock, initialTime);

        assertEquals(0, pause.getCurrentOption());
        assertEquals(initialTime, pause.getInitialTime());
        assertEquals(battlefieldMock, pause.getCallingBattlefield());
        assertEquals("#000000", pause.getBackgroundColor());
        assertEquals("#FFFFFF", pause.getStringColor());
        assertEquals("#FFDD00", pause.getHighlightColor());

        List<String> exceptedOptions = Arrays.asList("resume", "quit");
        assertEquals(exceptedOptions, pause.getOptions());
    }

    @Test
    public void selectNextOptionTest() {
        Battlefield battlefieldMock = mock(Battlefield.class);
        Pause pause = new Pause(battlefieldMock, 0L);

        pause.selectNextOption();
        assertEquals(1, pause.getCurrentOption());

        pause.selectNextOption();
        assertEquals(0, pause.getCurrentOption());
    }

    @Test
    public void selectPreviousOptionTest() {
        Battlefield battlefieldMock = mock(Battlefield.class);
        Pause pause = new Pause(battlefieldMock, 0L);

        pause.selectPreviousOption();
        assertEquals(1, pause.getCurrentOption());

        pause.selectPreviousOption();
        assertEquals(0, pause.getCurrentOption());
    }
}
