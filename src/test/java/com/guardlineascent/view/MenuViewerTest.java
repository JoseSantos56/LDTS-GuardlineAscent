package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class MenuViewerTest {
    private MenuViewer menuViewer;
    private Menu model;
    private GUI gui;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(Menu.class);
        menuViewer = new MenuViewer(model);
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

        menuViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("GUARDLINE ASCENT", stringColor, backColor, 6);
        verify(gui,times(1)).drawCenteredText(test,highLightColor,backColor,12);
        verify(gui,times(1)).drawCenteredText("ldts 25/26 project | 15-03",stringColor,backColor,29);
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
        when(model.getStringColor()).thenReturn(stringColor);

        menuViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("GUARDLINE ASCENT", stringColor, backColor, 6);
        verify(gui,times(1)).drawCenteredText(test,stringColor,backColor,12);
        verify(gui,times(1)).drawCenteredText("ldts 25/26 project | 15-03",stringColor,backColor,29);
    }

}
