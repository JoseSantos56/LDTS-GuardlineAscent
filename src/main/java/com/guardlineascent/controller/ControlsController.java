package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;
import com.guardlineascent.model.Menu;
import com.guardlineascent.state.MenuState;

import java.io.IOException;

public class ControlsController extends Controller<Controls> {
    public ControlsController(Controls model) {
        super(model);
    }
    @Override
    public void step(Game game, GUI.ACTION action, Character character, long time, int screenHeight) throws IOException {
        if (action == GUI.ACTION.ESCAPE || action == GUI.ACTION.SELECT) {
            game.setState(new MenuState(new Menu()));
        }
    }
}
