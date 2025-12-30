package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class ControlsViewerTest {
    private ControlsViewer controlsViewer;
    private Controls model;
    private GUI gui;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(Controls.class);
        controlsViewer = new ControlsViewer(model);
    }

    @Test
    void drawModel(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";

        String test = "Test";
        List<String> controls = Arrays.asList(test);

        when(model.getBackgroundColor()).thenReturn(backColor);

        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getControls()).thenReturn(controls);
        int y = 13;

        controlsViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("CONTROLS",stringColor,backColor,7);
        verify(gui,times(1)).drawCenteredText("Test",stringColor,backColor,y);
        verify(gui,times(1)).drawCenteredText("press ESCAPE to return to the menu",stringColor,backColor,27);
    }

}
