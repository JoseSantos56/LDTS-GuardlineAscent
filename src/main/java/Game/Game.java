package Game;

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
    private Settings lastSettings;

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
            currentScreen = new Home(null, null, null);
            lastSettings = new Settings();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean processKey(KeyStroke key) {
        boolean result = true;
        if (currentScreen instanceof Home && key.getKeyType() == KeyType.Enter) {
            switch (((Home) currentScreen).getSelectIndex()) {
                case 0 -> Start();
                case 1 -> Settings();
                case 2 -> result = false;
            }
        } else if (currentScreen instanceof Settings && key.getKeyType() == KeyType.Enter && ((Settings) currentScreen).getSelectIndex() == ((Settings) currentScreen).getHomeOptions().size() - 1) {
            ((Settings) currentScreen).resetSelectIndex();
            returnFromSettings((Settings) currentScreen);
        }
        else {
            currentScreen.processKey(key);
        }
        return result;
    }

    public GameScreen getCurrentScreen(){
        return currentScreen;
    }

    private void draw() throws IOException {
        screen.clear();
        currentScreen.draw(screen.newTextGraphics());
        screen.refresh();
    }

    private void setScreen(GameScreen newScreen) {
        this.currentScreen = newScreen;
    }

    private void Start() {
        setScreen(new Arena(lastSettings));
    }

    private void Settings() {
        setScreen(lastSettings);
    }

    private void setLastSettings(Settings settings) {
        lastSettings = settings;
    }

    private void returnFromSettings(Settings settings) {
        setLastSettings(settings);
        setScreen(new Home(settings.getHomepageBackgroundColor(), settings.getHomepageStringColor(), settings.getHomepageHighlightColor()));
    }

    public void run() {
        while (true) {
            try {
                draw();
                KeyStroke key = screen.readInput();
                if (key.getKeyType() == KeyType.EOF || (!processKey(key))) {
                    screen.close();
                    break;
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}