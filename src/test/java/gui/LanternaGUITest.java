/*package com.guardlineascent.gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class LanternaGUITest {
    private LanternaGUI lanternaGUI;
    private Screen screen;
    private TextGraphics textGraphics;

    @BeforeEach
    public void setUp() throws Exception {
        screen = mock(Screen.class);
        textGraphics = mock(TextGraphics.class);
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        lanternaGUI = new LanternaGUI(screen, 20, 20);
    }

    @Test
    public void getActionTest() throws IOException {
        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.ArrowUp));
        assertEquals(GUI.ACTION.ARROW_UP, lanternaGUI.getAction());

        when(screen.pollInput()).thenReturn(new KeyStroke('w',false, false));
        assertEquals(GUI.ACTION.SHOOT_UP, lanternaGUI.getAction());

        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.EOF));
        assertEquals(GUI.ACTION.SHUTDOWN, lanternaGUI.getAction());

        when(screen.pollInput()).thenReturn(null);
        assertEquals(GUI.ACTION.NONE, lanternaGUI.getAction());
    }

    @Test
    public void getActionAndCharTest() throws IOException {
        when(screen.pollInput()).thenReturn(new KeyStroke('a', false, false));
        GUI.Input input = lanternaGUI.getActionAndChar();

        assertEquals(GUI.ACTION.INVALID, input.action());
        assertEquals('a', input.c());

        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.Backspace));
        GUI.Input inputBack = lanternaGUI.getActionAndChar();
        assertEquals(GUI.ACTION.BACK, inputBack.action());
        assertNull(inputBack.c());
    }

    @Test
    public void drawElementsTest() {
        Position position = new Position(10, 5);

        lanternaGUI.drawPlayer(position);
        verify(textGraphics, atLeastOnce()).setBackgroundColor(any(TextColor.class));
        verify(textGraphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
        verify(textGraphics, atLeastOnce()).putString(anyInt(),anyInt(),anyString());

        lanternaGUI.drawShooter(position,false);
        verify(textGraphics,atLeastOnce()).setForegroundColor(any(TextColor.class));

        lanternaGUI.drawShooter(position,true);
        verify(textGraphics,atLeastOnce()).setForegroundColor(any(TextColor.class));
    }

    @Test
    public void drawCenteredTextTest() {
        lanternaGUI.drawCenteredText("Test","#FFFFFF", "#000000", 2);
        verify(textGraphics).putString(anyInt(),anyInt(),anyString());
    }

    @Test
    public void screenLifecycleTest() throws IOException {
        lanternaGUI.clear();
        verify(screen,times(1)).clear();

        lanternaGUI.refresh();
        verify(screen,times(1)).refresh();

        lanternaGUI.close();
        verify(screen,times(1)).close();
    }
}
 */
