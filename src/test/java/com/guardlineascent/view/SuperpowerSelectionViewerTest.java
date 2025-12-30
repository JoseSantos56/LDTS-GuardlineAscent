package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Settings;
import com.guardlineascent.model.SuperpowerSelection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class SuperpowerSelectionViewerTest {
    private SuperpowerSelectionViewer superpowerSelectionViewer;
    private SuperpowerSelection model;
    private GUI gui;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(SuperpowerSelection.class);
        superpowerSelectionViewer= new SuperpowerSelectionViewer(model);
    }

    @Test
    void drawModelIf(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";

        String highLightColor = "00FF00";

        List<String> options = Arrays.asList("1","2","3","4");

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getOptions()).thenReturn(options);

        when(model.getCurrentOption()).thenReturn(0);
        when(model.getHighlightColor()).thenReturn(highLightColor);

        superpowerSelectionViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("SUPERPOWER SELECTION", stringColor, backColor, 7);
        verify(gui,times(1)).drawCenteredText("1",highLightColor,backColor,14);
        verify(gui,times(1)).drawCenteredText("2",stringColor,backColor,17);
        verify(gui,times(1)).drawCenteredText("4",stringColor,backColor,27);

    }

}
