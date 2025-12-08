package com.guardlineascent.model;

import com.googlecode.lanterna.input.KeyStroke;

public abstract class GameScreen {
    public abstract void processKey(KeyStroke key);
}