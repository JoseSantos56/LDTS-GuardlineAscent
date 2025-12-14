package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Menu;
import com.guardlineascent.state.PlayState;

public class BattlefieldController extends Controller<Battlefield> {
    public BattlefieldController(Battlefield model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action) {

    }
}