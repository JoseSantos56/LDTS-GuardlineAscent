package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.state.PlayState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.ArgumentCaptor;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class SuperpowerSelectionControllerTest {
    private SuperpowerSelectionController controller;
    private SuperpowerSelection model;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(SuperpowerSelection.class);
        game = mock(Game.class);
        controller = new SuperpowerSelectionController(model);
    }

    @Test
    public void stepNavigationAndShutdownTest() throws IOException {
        controller.step(game, GUI.ACTION.ARROW_UP, null, 0, 0);
        verify(model, times(1)).selectPreviousOption();

        controller.step(game, GUI.ACTION.ARROW_DOWN, null, 0, 0);
        verify(model, times(1)).selectNextOption();

        controller.step(game, GUI.ACTION.SHUTDOWN, null, 0, 0);
        verify(game).setState(null);
    }

    @Test
    public void selectSuperpowersTest() throws IOException {
        for (int i = 0; i <= 2; i++) {
            reset(game);
            when(model.getCurrentOption()).thenReturn(i);

            controller.step(game, GUI.ACTION.SELECT, null, 1000L, 100);

            ArgumentCaptor<PlayState> captor = ArgumentCaptor.forClass(PlayState.class);
            verify(game).setState(captor.capture());
            assertNotNull(captor.getValue());
        }
    }

    @Test
    public void selectOption3BackTest() throws IOException {
        when(model.getCurrentOption()).thenReturn(3);
        controller.step(game, GUI.ACTION.SELECT, null, 0, 0);
        verify(game).setHomeState();
    }

    @Test
    public void selectDefaultActionTest() throws IOException {
        controller.step(game, GUI.ACTION.NONE, null, 0, 0);

        verifyNoInteractions(game);
        verify(model, never()).selectNextOption();
    }
}
