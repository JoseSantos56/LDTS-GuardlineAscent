package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.gui.LanternaGUI;
import com.guardlineascent.model.*;
import com.guardlineascent.state.PlayState;

public class GameOverController extends Controller<GameOver> {
    public GameOverController(GameOver model) {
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
        }
    }
}