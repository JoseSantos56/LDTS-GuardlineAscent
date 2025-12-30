package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Pause;
import com.guardlineascent.model.Settings;
import com.guardlineascent.view.PauseViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class SettingsViewerTest {
    private SettingsViewer settingsViewer;
    private Settings model;
    private GUI gui;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(Settings.class);
        settingsViewer = new SettingsViewer(model);
    }

    @Test
    void drawModelIf(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";

        String highLightColor = "00FF00";

        List<String> options = Arrays.asList("1","2","3","4","5","6","7","8");

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getOptions()).thenReturn(options);

        when(model.getCurrentOption()).thenReturn(0);
        when(model.getHighlightColor()).thenReturn(highLightColor);

        settingsViewer.drawModel(gui);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("SETTINGS", stringColor, backColor, 3);
        verify(gui,times(1)).drawCenteredText("1",highLightColor,backColor,8);
        verify(gui,times(1)).drawCenteredText("2",stringColor,backColor,11);
        verify(gui,times(1)).drawCenteredText("8",stringColor,backColor,30);

    }

}
