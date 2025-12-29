package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;

public class ControlsController extends Controller<Controls> {
    public ControlsController(Controls model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        switch (action) {
            case SHUTDOWN:
                game.setState(null);
                break;
            case ESCAPE:
                game.setHomeState();
                break;
            default:
                break;
        }
    }
}
