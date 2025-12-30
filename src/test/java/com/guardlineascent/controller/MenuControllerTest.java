package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;
import com.guardlineascent.state.ControlsState;
import com.guardlineascent.state.SuperpowerSelectionState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;

public class MenuControllerTest {
    private MenuController controller;
    private Menu model;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(Menu.class);
        game = mock(Game.class);
        controller = new MenuController(model);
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
    public void selectOption0SuperpowerTest() {
        when(model.getCurrentOption()).thenReturn(0);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);

        verify(game).setState(any(SuperpowerSelectionState.class));
    }

    @Test
    public void selectOption1ControlsTest() {
        when(model.getCurrentOption()).thenReturn(1);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);

        verify(game).setState(any(ControlsState.class));
    }

    @Test
    public void selectOption2SettingsTest() {
        when(model.getCurrentOption()).thenReturn(2);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);

        verify(game).setSettingsState();
    }

    @Test
    public void selectOption3ExitTest() {
        when(model.getCurrentOption()).thenReturn(3);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);

        verify(game).setState(null);
    }

    @Test
    public void selectDefaultActionTest() {
        controller.step(game, GUI.ACTION.NONE, null, 0,0);

        verifyNoInteractions(game);
    }
}
