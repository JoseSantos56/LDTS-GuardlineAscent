package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Pause;
import com.guardlineascent.state.PlayState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;

public class PauseControllerTest {
    private PauseController controller;
    private Pause model;
    private Game game;
    private Battlefield battlefield;

    @BeforeEach
    public void setUp() {
        model = mock(Pause.class);
        game = mock(Game.class);
        battlefield = mock(Battlefield.class);

        when(model.getCallingBattlefield()).thenReturn(battlefield);
        controller = new PauseController(model);
    }

    @Test
    public void stepArrowUpTest() {
        controller.step(game, GUI.ACTION.ARROW_UP, null, 0,0);
        verify(model, times(1)).selectPreviousOption();
    }

    @Test
    public void stepArrowDownTest() {
        controller.step(game, GUI.ACTION.ARROW_DOWN, null, 0,0);
        verify(model, times(1)).selectNextOption();
    }

    @Test
    public void stepShutdownTest() {
        controller.step(game, GUI.ACTION.SHUTDOWN, null, 0,0);
        verify(game).setState(null);
    }

    @Test
    public void selectOption0ResumeTest() {
        when(model.getCurrentOption()).thenReturn(0);
        when(model.getInitialTime()).thenReturn(1000L);
        long currentTime = 5000L;
        controller.step(game, GUI.ACTION.SELECT, null, currentTime,0);

        verify(battlefield).addPauseTime(4000L);
        verify(game).setState(any(PlayState.class));
    }

    @Test
    public void selectOption1ExitTest() {
        when(model.getCurrentOption()).thenReturn(1);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);

        verify(game).setHomeState();
    }

    @Test
    public void selectDefaultActionTest() {
        controller.step(game, GUI.ACTION.NONE, null, 0,0);

        verifyNoInteractions(game);
        verify(model, never()).selectPreviousOption();
        verify(model, never()).selectNextOption();
    }

}
