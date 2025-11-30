package Game;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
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

    public void openPlayerColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getPlayerColor(), 0);
        setScreen(colorInput);
    }

    public void openHomepageBackgroundColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getHomepageBackgroundColor(), 1);
        setScreen(colorInput);
    }

    public void openHomepageStringColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getHomepageStringColor(), 2);
        setScreen(colorInput);
    }

    public void openHomepageHighlightColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getHomepageHighlightColor(), 3);
        setScreen(colorInput);
    }

    public void openBackgroundColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getBackgroundColor(), 4);
        setScreen(colorInput);
    }

    public void openStringColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getStringColor(), 5);
        setScreen(colorInput);
    }

    public void openHighlightColorSelection(Settings settings) {
        ColorInput colorInput = new ColorInput(settings.getBackgroundColor(), settings.getStringColor(), settings.getHighlightColor(), 6);
        setScreen(colorInput);
    }

    private boolean processKey(KeyStroke key) {
        boolean result = true;
        if (currentScreen instanceof Home && key.getKeyType() == KeyType.Enter) {
            switch (((Home) currentScreen).getSelectIndex()) {
                case 0 -> Start();
                case 1 -> Settings();
                case 2 -> result = false;
            }
        } else if (currentScreen instanceof Settings && key.getKeyType() == KeyType.Enter) {
            switch (((Settings) currentScreen).getSelectIndex()) {
                case 0 -> openPlayerColorSelection((Settings) currentScreen);
                case 1 -> openHomepageBackgroundColorSelection((Settings) currentScreen);
                case 2 -> openHomepageStringColorSelection((Settings) currentScreen);
                case 3 -> openHomepageHighlightColorSelection((Settings) currentScreen);
                case 4 -> openBackgroundColorSelection((Settings) currentScreen);
                case 5 -> openStringColorSelection((Settings) currentScreen);
                case 6 -> openHighlightColorSelection((Settings) currentScreen);
                case 7 -> {
                    ((Settings) currentScreen).resetSelectIndex();
                    returnFromSettings((Settings) currentScreen);
                }
            }
        } else if (currentScreen instanceof ColorInput && key.getKeyType() == KeyType.Escape) {
            returnFromColorInput(null, -1);
        } else if (currentScreen instanceof ColorInput && key.getKeyType() == KeyType.Enter) {
            String color = ((ColorInput) currentScreen).getColor();
            if (isValidColor(color)) returnFromColorInput(color, ((ColorInput) currentScreen).getIndex());
            else ((ColorInput) currentScreen).printErrorMessage();
        } else if (currentScreen instanceof Arena && key.getKeyType() == KeyType.Escape) {
            returnFromArena();
        } else {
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
        setScreen(new Arena(lastSettings.getPlayerColor()));
    }

    private void Settings() {
        setScreen(lastSettings);
    }

    private void setLastSettings(Settings settings) {
        lastSettings = settings;
    }

    private void returnFromSettings(Settings settings) {
        setLastSettings(settings);
        setScreen(new Home(lastSettings.getHomepageBackgroundColor(), lastSettings.getHomepageStringColor(), lastSettings.getHomepageHighlightColor()));
    }

    private boolean isValidColor(String color) {
        return !(color.length() < 6);
    }

    private void returnFromColorInput(String color, int index) {
        if (color != null) {
            String symbol = "#";
            String finalColor = symbol.concat(color);
            switch (index) {
                case 0 -> lastSettings.setPlayerColor(finalColor);
                case 1 -> lastSettings.setHomepageBackgroundColor(finalColor);
                case 2 -> lastSettings.setHomepageStringColor(finalColor);
                case 3 -> lastSettings.setHomepageHighlightColor(finalColor);
                case 4 -> lastSettings.setBackgroundColor(finalColor);
                case 5 -> lastSettings.setStringColor(finalColor);
                case 6 -> lastSettings.setHighlightColor(finalColor);
            }
        }
        setScreen(lastSettings);
    }

    private void returnFromArena() {
        setScreen(new Home(lastSettings.getHomepageBackgroundColor(), lastSettings.getHomepageStringColor(), lastSettings.getHomepageHighlightColor()));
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