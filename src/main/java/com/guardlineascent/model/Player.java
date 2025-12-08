package com.guardlineascent.model;

import com.guardlineascent.ui.GenericGUI;

public class Player extends Element {
    public Player(String color, Position position, String figure) {
        super(color, position, figure);
    }

    @Override
    public void draw(GenericGUI gui) {
        gui.drawPlayer(color, position, figure);
    }
}