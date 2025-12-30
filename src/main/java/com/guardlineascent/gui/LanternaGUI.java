package com.guardlineascent.gui;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import com.guardlineascent.model.Position;

import static java.util.HexFormat.isHexDigit;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private int width;
    private int height;

    public LanternaGUI(int w, int h) throws IOException, FontFormatException, URISyntaxException {
        width = w;
        height = h;
        AWTTerminalFontConfiguration fontConfig = loadSquareFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
    }

    public LanternaGUI(Screen screen, int width, int height) {
        this.screen = screen;
        this.width = width;
        this.height = height;
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        Screen screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }

    private AWTTerminalFontConfiguration loadSquareFont() throws IOException, FontFormatException, URISyntaxException {
        URL resource = getClass().getClassLoader().getResource("fonts/square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 25);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        return fontConfig;
    }

    @Override
    public ACTION getAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.SHUTDOWN;

        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'w') return ACTION.SHOOT_UP;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 's') return ACTION.SHOOT_DOWN;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'a') return ACTION.SHOOT_LEFT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'd') return ACTION.SHOOT_RIGHT;

        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'r') return ACTION.ACTIVATE;

        if (keyStroke.getKeyType() == KeyType.ArrowUp) return ACTION.ARROW_UP;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return ACTION.ARROW_DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) return ACTION.ARROW_LEFT;
        if (keyStroke.getKeyType() == KeyType.ArrowRight) return ACTION.ARROW_RIGHT;

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        if (keyStroke.getKeyType() == KeyType.Escape) return ACTION.ESCAPE;

        return ACTION.INVALID;
    }

    @Override
    public Input getActionAndChar() throws IOException {
        KeyStroke k = screen.pollInput();

        if (k == null) return new Input(ACTION.NONE, null);

        if (k.getKeyType() == KeyType.EOF) return new Input(ACTION.SHUTDOWN, null);

        if (k.getKeyType() == KeyType.Character && isHexDigit(k.getCharacter())) return new Input(ACTION.INVALID, k.getCharacter());

        if (k.getKeyType() == KeyType.Enter) return new Input(ACTION.SELECT, null);

        if (k.getKeyType() == KeyType.Backspace) return new Input(ACTION.BACK, null);

        if (k.getKeyType() == KeyType.Escape) return new Input(ACTION.ESCAPE, null);

        return new Input(ACTION.INVALID, null);
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public void drawText(String text, String fgColor, String bgColor, Position position) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(fgColor));
        tg.setBackgroundColor(TextColor.Factory.fromString(bgColor));
        tg.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void drawFill(String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString(color));
        tg.fill(' ');
    }

    @Override
    public void drawCharacter(String color, char c, Position position) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString("#424242"));
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(position.getX(), position.getY(), "" + c);
    }

    @Override
    public void drawPlayer(Position position) {
        drawCharacter("#00E6FF", '!', position);
    }

    @Override
    public void drawWall(Position position) {
        drawCharacter("#FFFFFF", '+', position);
    }

    @Override
    public void drawObstacle(Position position) {
        drawCharacter("#FFFFFF", '@', position);
    }

    @Override
    public void drawDelimiter(Position position) {
        drawCharacter("#FFFFFF", '_', position);
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void drawShooter(Position position, boolean dead) {
        drawCharacter(dead ? "#000000" : "#FF0000", '~', position);
    }

    @Override
    public void drawKnight(Position position, boolean dead) {
        drawCharacter(dead ? "#000000" : "#FFDD00", '*', position);
    }

    @Override
    public void drawBullet(Position position, boolean fromEnemy) {
        drawCharacter(fromEnemy ? "#FF0000" : "#00E6FF", '.', position);
    }

    @Override
    public void drawGem(Position position) {
        drawCharacter("#F652FF", 'Y', position);
    }

    @Override
    public void drawCenteredText(String text, String fgColor, String bgColor, int y) {
        int horizontalCenter = (width - text.length()) / 2;

        drawText(text, fgColor, bgColor, new Position(horizontalCenter, y));
    }
}