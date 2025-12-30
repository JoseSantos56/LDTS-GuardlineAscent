package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.mockito.Mockito.*;

public class ColorSelectionViewerTest {
    private ColorSelectionViewer csv;
    private GUI gui;
    private ColorSelection model;

    @BeforeEach
    void setUp(){
        model = mock(ColorSelection.class);
        csv = new ColorSelectionViewer(model);
        gui = mock(GUI.class);
    }

    @Test
    void drawModelIfAndOthers(){
        String color = "#00FF00";
        when(model.getCurrentColor()).thenReturn(color);

        when(model.getNewColor()).thenReturn(color);

        when(model.isShowErrorMessage()).thenReturn(true);

        csv.drawModel(gui);

        verify(gui,times(1)).drawFill("#000000");
        verify(gui,times(1)).drawCenteredText("COLOR SELECTION", "#FFFFFF", "#000000", 4);
        verify(gui,times(1)).drawCenteredText("current value:", "#FFFFFF", "#000000", 11);
        verify(gui,times(1)).drawCenteredText(color,"#FFFFFF", "#000000", 14);
        verify(gui,times(1)).drawCenteredText(color,"#FFFFFF", "#000000", 22);
        verify(gui,times(1)).drawCenteredText("please provide a valid hex code.", "#FFFFFF", "#000000", 27);
    }

    @Test
    void drawModelElseAndOthers(){
        when(model.getCurrentColor()).thenReturn("");

        when(model.getNewColor()).thenReturn("");

        when(model.isShowErrorMessage()).thenReturn(false);

        csv.drawModel(gui);

        verify(gui,times(1)).drawFill("#000000");
        verify(gui,times(1)).drawCenteredText("COLOR SELECTION", "#FFFFFF", "#000000", 4);
        verify(gui,times(1)).drawCenteredText("current value:", "#FFFFFF", "#000000", 11);
        verify(gui,times(1)).drawCenteredText("none","#FFFFFF", "#000000", 14);
        verify(gui,times(1)).drawCenteredText("none","#FFFFFF", "#000000", 22);
    }

}
