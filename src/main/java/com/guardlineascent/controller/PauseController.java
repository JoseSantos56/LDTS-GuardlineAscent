package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Pause;
import com.guardlineascent.state.PlayState;

public class PauseController extends Controller<Pause> {
    public PauseController(Pause model) {
        super(model);
    }
    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        switch (action) {
            case SHUTDOWN:
                game.setState(null);
                break;
            case SELECT:
                switch (getModel().getCurrentOption()) {
                    case 0:
                        getModel().getCallingBattlefield().addPauseTime(time-getModel().getInitialTime());
                        game.setState(new PlayState(getModel().getCallingBattlefield()));
                        break;
                    case 1:
                        game.setHomeState();
                        break;
                }
                break;
            case ARROW_UP:
                getModel().selectPreviousOption();
                break;
            case ARROW_DOWN:
                getModel().selectNextOption();
                break;
            default:
                break;
        }
    }
}
