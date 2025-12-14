package com.guardlineascent.gui;

import com.googlecode.lanterna.input.KeyStroke;

import com.guardlineascent.Position;
import java.io.IOException;
import java.util.List;

public interface GUI {
    enum ACTION {UP, DOWN, LEFT, RIGHT, SELECT, NONE, SHUTDOWN}

    ACTION getAction() throws IOException;

    void drawFill(String color);
    void drawText(String text, String color, Position position);
    void drawButton(String text, String bgColor, String fgColor, Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
}
