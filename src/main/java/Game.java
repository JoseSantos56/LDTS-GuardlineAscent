import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class Game {
    private Screen screen;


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

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void run()  {
        while(true){
            try {
                draw();
                com.googlecode.lanterna.input.KeyStroke key = screen.readInput();
                if (key.getKeyType() == KeyType.EOF){
                    screen.close();
                    break;
                }
                if(key.getKeyType() == KeyType.Character && key.getCharacter() == 'q'){
                    screen.close();
                    break;
                }
            }
            catch (IOException e){
                e.printStackTrace();
            }
        }

    }

    private void draw() throws IOException{
        screen.clear();
        screen.newTextGraphics();
        screen.refresh();
    }
}
