package com.guardlineascent.ui;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.guardlineascent.model.*;

import java.io.IOException;
import java.util.List;

public class LanternaGUI implements GenericGUI {
    private Screen screen;
    private TextGraphics graphics;

    public LanternaGUI(Screen screen, TextGraphics graphics) {
        this.screen = screen;
        this.graphics = graphics;
    }

    public void drawPlayer(String color, Position position, String figure) {
        graphics.enableModifiers(SGR.BOLD);
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(position.getX(), position.getY(), figure);
    }

    private void selected_button(String s, int x, int y, String highlightColor, String backgroundColor){
        graphics.setBackgroundColor(TextColor.Factory.fromString(highlightColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.putString(x,y,s);
    }

    private void normal_button(String s, int x, int y, String backgroundColor, String stringColor){
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(x,y,s);
    }

    public void drawSettings(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor) {
        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(43,2,"Settings Page");

        // Set buttons
        for (int i =  0; i < homeOptions.size(); i++){
            int y = 6 + 3 * i;
            if(i == selectIndex){
                selected_button(homeOptions.get(i),40,y, highlightColor, backgroundColor);
            }
            else{
                normal_button(homeOptions.get(i),40,y, backgroundColor, stringColor);
            }
        }
    }

    public void drawHome(List<String> homeOptions, int selectIndex, String backgroundColor, String stringColor, String highlightColor) {
        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(44,7,"HOME PAGE");

        // Set buttons
        for (int i =  0; i < homeOptions.size(); i++){
            int y = 12 + 3 * i;
            if(i == selectIndex){
                selected_button(homeOptions.get(i),45,y, highlightColor, backgroundColor);
            }
            else{
                normal_button(homeOptions.get(i),45,y, backgroundColor, stringColor);
            }
        }
    }

    public void drawColorInput(boolean showErrorMessage, String errorMessage, String backgroundColor, String stringColor, String newColor, String currentColor) {
        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(43,4,"Color Input Page");

        graphics.putString(44,9,"Current Value:");

        if (!currentColor.isEmpty()) graphics.putString(47,12, currentColor);
        else graphics.putString(49,12,"None");

        graphics.putString(46,17,"New Value:");

        if (!newColor.isEmpty()) graphics.putString(47,20, newColor);
        else graphics.putString(49,20,"None");

        if (showErrorMessage) graphics.putString(35, 25, errorMessage);
    }

    public void drawArena(Player player) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fill(' ');
        drawPlayer(player.getColor(), player.getPosition(), player.getFigure());
    }

    public void draw(GameScreen currentScreen) {
        if (currentScreen instanceof Home) {
            Home home = (Home) currentScreen;
            drawHome(home.getHomeOptions(), home.getSelectIndex(), home.getBackgroundColor(), home.getStringColor(), home.getHighlightColor());
        } else if (currentScreen instanceof Settings) {
            Settings settings = (Settings) currentScreen;
            drawSettings(settings.getSettingsOptions(), settings.getSelectIndex(), settings.getBackgroundColor(), settings.getStringColor(), settings.getHighlightColor());
        } else if (currentScreen instanceof Arena) {
            Arena arena = (Arena) currentScreen;
            drawArena(arena.getPlayer());
        } else if (currentScreen instanceof ColorInput)  {
            ColorInput colorInput = (ColorInput) currentScreen;
            drawColorInput(colorInput.getShowErrorMessage(), colorInput.getErrorMessage(), colorInput.getBackgroundColor(), colorInput.getStringColor(), colorInput.getNewColor(), colorInput.getCurrentColor());
        }
    }

    public void clear() {
        screen.clear();
    }

    public void refresh() throws IOException {
        screen.refresh();
    }

    public KeyStroke readInput() throws IOException {
        return screen.readInput();
    }

    public void close() throws IOException {
        screen.close();
    }
}
