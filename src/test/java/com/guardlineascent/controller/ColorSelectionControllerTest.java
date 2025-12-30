package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Customizable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

public class ColorSelectionControllerTest {
    private ColorSelectionController controller;
    private ColorSelection model;
    private Customizable changingModel;;
    private Game game;

    @BeforeEach
    public void setUp() {
        model = mock(ColorSelection.class);
        changingModel = mock(Customizable.class);
        game = mock(Game.class);

        when(model.getChangingModel()).thenReturn(changingModel);
        when(model.getType()).thenReturn(Customizable.TYPE.BACKGROUND);

        controller = new ColorSelectionController(model);
    }

    @Test
    public void stepAddCharacterTest() {
        when(model.getNewColor()).thenReturn("FF00");

        controller.step(game, GUI.ACTION.NONE, 'a', 0, 0);

        verify(model).setNewColor("FF00A");
        verify(model).setShowErrorMessage(false);
    }

    @Test
    public void stepBackSpaceTest() {
        when(model.getNewColor()).thenReturn("FF0");

        controller.step(game, GUI.ACTION.BACK, null, 0, 0);

        verify(model).setNewColor("FF");
        verify(model).setShowErrorMessage(false);
    }

    @Test
    public void stepEscapeTest() {
        controller.step(game, GUI.ACTION.ESCAPE, null, 0, 0);
        verify(game).setSettingsState();
    }

//    @Test
//    public void stepShutdownTest() {
//        controller.step(game, GUI.ACTION.SHUTDOWN, null, 0, 0);
//        verify(game).setSettingsState();
//    }

    @Test
    public void stepSelectInvalidColorTest() {
        when(model.getNewColor()).thenReturn("123");

        controller.step(game, GUI.ACTION.SELECT, null, 0, 0);

        verify(model).setShowErrorMessage(true);
        verify(changingModel, never()).setBackgroundColor(anyString());
    }

    @Test
    public void stepSelectValidBackgroundColorTest() {
        when(model.getNewColor()).thenReturn("FFFFFF");
        when(model.getType()).thenReturn(Customizable.TYPE.BACKGROUND);

        controller = new ColorSelectionController(model);

        controller.step(game, GUI.ACTION.SELECT, null, 0, 0);

        verify(changingModel).setBackgroundColor("#FFFFFF");
        verify(game).setSettingsState();
    }

//    @Test
//    public void stepSelectValidStringColorTest() {
//        when(model.getNewColor()).thenReturn("000000");
//        when(model.getType()).thenReturn(Customizable.TYPE.STRING);
//
//        controller = new ColorSelectionController(model);
//
//        controller.step(game, GUI.ACTION.SELECT, null, 0, 0);
//
//        verify(changingModel).setBackgroundColor("#000000");
//    }

//    @Test
//    public void stepSelectValidHighlightColorTest() {
//        when(model.getNewColor()).thenReturn("FFDD00");
//        when(model.getType()).thenReturn(Customizable.TYPE.HIGHLIGHT);
//
//        controller = new ColorSelectionController(model);
//
//        controller.step(game, GUI.ACTION.SELECT, null, 0, 0);
//
//        verify(changingModel).setBackgroundColor("#FFDD00");
//    }
}
