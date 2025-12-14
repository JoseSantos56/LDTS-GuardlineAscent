package com.guardlineascent.gui;

import com.googlecode.lanterna.input.KeyStroke;

import com.guardlineascent.Position;
import java.io.IOException;
import java.util.List;

public interface GUI {
    enum ACTION {LIST_UP, LIST_DOWN, PLAY_UP, PLAY_DOWN, LEFT, RIGHT, SELECT, NONE, SHUTDOWN}

    ACTION getAction() throws IOException;

    void drawFill(String color);
    void drawText(String text, String fgColor, String bgColor, Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
}
