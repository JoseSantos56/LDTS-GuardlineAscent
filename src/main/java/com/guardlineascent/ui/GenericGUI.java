package com.guardlineascent.ui;

import com.googlecode.lanterna.input.KeyStroke;
import com.guardlineascent.model.GameScreen;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;

import java.io.IOException;
import java.util.List;

public interface GenericGUI {
    void draw(GameScreen currentScreen);
    void drawPlayer(String color, Position position, String figure);
    void drawSettings(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor);
    void drawHome(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor);
    void drawColorInput(boolean showErrorMessage, String errorMessage, String backgroundColor, String stringColor, String newColor, String currentColor);
    void drawArena(Player player);
    void clear();
    void refresh() throws IOException;
    KeyStroke readInput() throws IOException; // switch from KeyStroke to some yet to be created class InputEvent might be needed in case of switching to another GUI
    void close() throws IOException;
}