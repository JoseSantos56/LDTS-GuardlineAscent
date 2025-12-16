package com.guardlineascent.gui;

import com.googlecode.lanterna.input.KeyStroke;
import com.guardlineascent.model.Position;
import java.io.IOException;

public interface GUI {
    enum ACTION {LIST_UP, LIST_DOWN, PLAY_UP, PLAY_DOWN, SHOOT_UP, SHOOT_DOWN, SHOOT_LEFT, SHOOT_RIGHT, ACTIVATE, LEFT, RIGHT, SELECT, BACK, ESCAPE, NONE, SHUTDOWN, INVALID}

    record Input(ACTION action, Character c) {};

    ACTION getAction() throws IOException;

    Input getActionAndChar() throws IOException;

    void drawFill(String color);
    void drawText(String text, String fgColor, String bgColor, Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void drawCharacter(String color, char c, Position position);
    void drawPlayer(String color, Position position);
}
