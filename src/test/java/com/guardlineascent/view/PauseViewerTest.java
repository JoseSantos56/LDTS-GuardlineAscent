package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Pause;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class PauseViewerTest {
    private PauseViewer pauseViewer;
    private Pause model;
    private GUI gui;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(Pause.class);
        pauseViewer = new PauseViewer(model);
    }

    @Test
    void drawModelIf(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";

        String highLightColor = "00FF00";

        String test = "Test";
        List<String> options = Arrays.asList(test);

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getOptions()).thenReturn(options);

        when(model.getCurrentOption()).thenReturn(0);
        when(model.getHighlightColor()).thenReturn(highLightColor);

        pauseViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);//
        verify(gui,times(1)).drawCenteredText("PAUSE PAGE", stringColor, backColor, 10);
        verify(gui,times(1)).drawCenteredText(test,highLightColor,backColor,17);
    }

    @Test
    void drawModelElse(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";


        String test = "Test";
        List<String> options = Arrays.asList(test);

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getOptions()).thenReturn(options);

        when(model.getCurrentOption()).thenReturn(1);

        pauseViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("PAUSE PAGE", stringColor, backColor, 10);
        verify(gui,times(1)).drawCenteredText(test,stringColor,backColor,17);
    }

}
