import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class Game {
    private Screen screen;
    private Home home;
    public Game() {
        try {
            // Terminal set up
            TerminalSize terminalsize = new TerminalSize(100,30);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
            Terminal terminal = terminalFactory.setInitialTerminalSize(terminalsize).createTerminal();
            screen = new TerminalScreen(terminal);
            // Cursor desativado
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();
            home = new Home();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void run()  {
        while(true){
            try {
                draw();
                com.googlecode.lanterna.input.KeyStroke key = screen.readInput();
                processKey(key);
                if (key.getKeyType() == KeyType.EOF){
                    screen.close();
                    break;
                }
            }
            catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    private void processKey(com.googlecode.lanterna.input.KeyStroke key){
        switch (key.getKeyType()) {
            case ArrowUp    -> home.moveUp();
            case ArrowDown  -> home.moveDown();
//            case Enter      -> selectOption(home.getSelect_index());
        }
    }

//    private void selectOption(int select_index){
//        switch (select_index){
//            case 0  ->  Start();  // Start game classe
//            case 1  ->  Settings();  // Settings classe
//            case 2  ->  Exit();  // Exit button classe
//        }
//    }

    private void draw() throws IOException{
        screen.clear();
        home.draw(screen.newTextGraphics());
        screen.refresh();
    }
}
