package com.guardlineascent.ui;

import com.googlecode.lanterna.input.KeyStroke;

public abstract class GameScreen {
    public abstract void draw(GenericGUI gui);
    public abstract void processKey(KeyStroke key);
}