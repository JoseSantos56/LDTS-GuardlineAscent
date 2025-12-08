package com.guardlineascent.ui;

import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;

import java.util.List;

public interface GenericGUI {
    void drawPlayer(String color, Position position, String figure);
    void drawSettings(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor);
    void drawHome(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor);
    void drawColorInput(boolean showErrorMessage, String errorMessage, String backgroundColor, String stringColor, String newColor, String currentColor);
    void drawArena(Player player);
}
