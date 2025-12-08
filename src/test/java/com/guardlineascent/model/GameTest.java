package com.guardlineascent.model;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.guardlineascent.ui.GenericGUI;
import com.guardlineascent.ui.Home;
import com.guardlineascent.ui.LanternaGUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;

public class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        try {
            TerminalSize terminalsize = new TerminalSize(100,30);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
            Terminal terminal = terminalFactory.setInitialTerminalSize(terminalsize).createTerminal();
            Screen screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();
            GenericGUI gui = new LanternaGUI(screen, screen.newTextGraphics());
            game = new Game(gui);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void startInHomescreen(){
        assertInstanceOf(Home.class, game.getCurrentScreen());
    }

//    @Test
//    void testExit(){
//        Home home = (Home)game.getCurrentScreen();
//        home.setIndex(2);
//        KeyStroke enterKey = mock(KeyStroke.class);
//        Mockito.when(enterKey.getKeyType()).thenReturn(KeyType.Enter);
//    }

//    @Test
//    void testscreeninicialization(){
//        Screen mockScreen = mock(Screen.class);
//        Game game = new Game();
//
//
//        game.run();
//
//    }
}