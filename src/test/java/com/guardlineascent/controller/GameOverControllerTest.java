package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;
import com.guardlineascent.model.GameOver;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;

public class GameOverControllerTest {
    private GameOverController controller;
    private GameOver model;;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(GameOver.class);
        game = mock(Game.class);
        controller = new GameOverController(model);
    }

    @Test
    public void stepShutdownTest() {
        controller.step(game, GUI.ACTION.SHUTDOWN, null, 0, 0);
        verify(game, times(1)).setState(null);
    }

    @Test
    public void stepEscapeTest() {
        controller.step(game, GUI.ACTION.ESCAPE, null, 0, 0);
        verify(game, times(1)).setHomeState();
    }

    @Test
    public void stepDefaultActionTest() {
        controller.step(game, GUI.ACTION.NONE, null, 0, 0);
        verify(game, never()).setHomeState();
        verify(game, never()).setState(any());
    }
}
