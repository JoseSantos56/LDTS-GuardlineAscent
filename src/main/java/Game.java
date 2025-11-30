import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class Game {
    private Screen screen;
    private GameScreen currentScreen;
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
            currentScreen = new Home();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void processKey(KeyStroke key){
        if (currentScreen instanceof Home && key.getKeyType() == KeyType.Enter) {
            switch (((Home) currentScreen).getSelect_index()) {
              //  case 0 -> Start();  // Start game classe (Chama um função como o start que depois entra na classe arena (onde decorre o jogo))  !! PARA TROCAR DE SCREEN USAR setScreen
              //  case 1 -> Settings();  // Settings classe (Chama um função como o exit que depois entra na classe settings)
                case 2 -> Exit();  // Exit button
            }
        }
        else{
            currentScreen.processKey(key);
        }
    }

    private void Exit(){
        try {
            screen.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setScreen(GameScreen newScreen){
        this.currentScreen = newScreen;
    }

    public void run()  {
        while(true){
            try {
                draw();
                KeyStroke key = screen.readInput();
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


    private void draw() throws IOException{
        screen.clear();
        currentScreen.draw(screen.newTextGraphics());
        screen.refresh();
    }
}
