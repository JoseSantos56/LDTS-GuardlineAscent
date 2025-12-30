package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Settings;
import com.guardlineascent.state.ColorSelectionState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;

public class SettingsControllerTest {
    private SettingsController controller;
    private Settings model;
    private Menu homeStateModel;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(Settings.class);
        game = mock(Game.class);
        homeStateModel = mock(Menu.class);

        when(model.getHomeStateModel()).thenReturn(homeStateModel);
        controller = new SettingsController(model);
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
    public void selectHomeBackgroundTest() {
        when(model.getCurrentOption()).thenReturn(0);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

    @Test
    public void selectHomeStringTest() {
        when(model.getCurrentOption()).thenReturn(1);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

    @Test
    public void selectHomeHighlightTest() {
        when(model.getCurrentOption()).thenReturn(2);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

    @Test
    public void selectSettingsBackgroundTest() {
        when(model.getCurrentOption()).thenReturn(3);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

    @Test
    public void selectSettingsStringTest() {
        when(model.getCurrentOption()).thenReturn(4);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

    @Test
    public void selectSettingsHighlightTest() {
        when(model.getCurrentOption()).thenReturn(5);
        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
        verify(game).setState(any(ColorSelectionState.class));
    }

//    @Test
//    public void selectResetColorsTest() {
//        when(model.getCurrentOption()).thenReturn(6);
//        controller.step(game, GUI.ACTION.SELECT, null, 0,0);
//        verify(game).setHomeState();
//        verify(model).setCurrentOption(0);
//    }

    @Test
    public void stepDefaultActionTest() {
        controller.step(game, GUI.ACTION.NONE, null, 0,0);
        verifyNoMoreInteractions(game);
    }

}
