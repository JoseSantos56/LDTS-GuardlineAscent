package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Controls;
import com.guardlineascent.model.Customizable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;

public class ControlsControllerTest {
    private ControlsController controller;
    private Controls model;;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(Controls.class);
        game = mock(Game.class);
        controller = new ControlsController(model);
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
    public void stepNoneActionTest() {
        controller.step(game, GUI.ACTION.NONE, null, 0, 0);
        verify(game, never()).setHomeState();
        verify(game, never()).setState(any());
    }
}
