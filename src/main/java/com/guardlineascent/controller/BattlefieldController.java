package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;

public class BattlefieldController extends Controller<Battlefield> {
    public BattlefieldController(Battlefield model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c) {
        switch (action) {
            case SHUTDOWN:
                game.setState(null);
                break;
        }
    }
}