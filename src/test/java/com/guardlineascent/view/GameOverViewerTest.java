package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.GameOver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameOverViewerTest {
    private GameOverViewer gameOverViewer;
    private GUI gui;
    private GameOver model;

    @BeforeEach
    void setUp(){
        gui = mock(GUI.class);
        model = mock(GameOver.class);
        gameOverViewer = new GameOverViewer(model);
    }

    @Test
    void drawModelIf(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";
        long finalHp = 1000;
        long totalTime = 12000L;
        long secondsSpent = 12;

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getFinalHp()).thenReturn((int) finalHp);

        when(model.getTotalTime()).thenReturn(totalTime);

        gameOverViewer.drawModel(gui);

        verify(gui,times(1)).drawCenteredText("time spent: " + secondsSpent / 60 + " min " + secondsSpent % 60 + " sec", stringColor, backColor, 12);

        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("you WON!", stringColor, backColor, 6);
        verify(gui,times(1)).drawCenteredText("final hp: " + finalHp, stringColor, backColor, 15);
        verify(gui,times(1)).drawCenteredText("total points: " + 100 * finalHp / secondsSpent, stringColor, backColor, 19);
        verify(gui,times(1)).drawCenteredText("press ESCAPE to return to the menu",stringColor,backColor,27);
    }

    @Test
    void drawModelElse(){
        String backColor = "#FFFFFF";
        String stringColor = "#000000";
        long finalHp = 0;
        long totalTime = 12000L;
        long secondsSpent = 12;

        when(model.getBackgroundColor()).thenReturn(backColor);
        when(model.getStringColor()).thenReturn(stringColor);

        when(model.getFinalHp()).thenReturn((int) finalHp);

        when(model.getTotalTime()).thenReturn(totalTime);

        gameOverViewer.drawModel(gui);

        verify(gui,times(1)).drawCenteredText("time spent: " + secondsSpent / 60 + " min " + secondsSpent % 60 + " sec", stringColor, backColor, 12);


        verify(gui,times(1)).drawFill(backColor);
        verify(gui,times(1)).drawCenteredText("GAME OVER", stringColor, backColor, 6);
        verify(gui,times(1)).drawCenteredText("better luck next time :)",stringColor,backColor, 16);
        verify(gui,times(1)).drawCenteredText("press ESCAPE to return to the menu",stringColor,backColor,27);
    }

}
