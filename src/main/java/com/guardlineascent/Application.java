package com.guardlineascent;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.guardlineascent.model.Game;
import com.guardlineascent.ui.GenericGUI;
import com.guardlineascent.ui.LanternaGUI;

import java.io.IOException;

public class Application {
    public static void main(String[] args) {
        try {
            // Terminal set up
            TerminalSize terminalsize = new TerminalSize(100,30);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
            Terminal terminal = terminalFactory.setInitialTerminalSize(terminalsize).createTerminal();
            Screen screen = new TerminalScreen(terminal);
            // Cursor desativado
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();
            GenericGUI gui = new LanternaGUI(screen, screen.newTextGraphics());
            Game game = new Game(gui);
            game.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
