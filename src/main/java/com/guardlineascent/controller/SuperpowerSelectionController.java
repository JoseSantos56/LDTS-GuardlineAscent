package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.*;
import com.guardlineascent.state.PlayState;

public class SuperpowerSelectionController extends Controller<SuperpowerSelection> {
    public SuperpowerSelectionController(SuperpowerSelection model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time) {
        switch (action) {
            case SHUTDOWN:
                game.setState(null);
                break;
            case LIST_UP:
                getModel().selectPreviousOption();
                break;
            case LIST_DOWN:
                getModel().selectNextOption();
                break;
            case SELECT:
                switch (getModel().getCurrentOption()) {
                    case 0:
                        game.setState(new PlayState(new Battlefield(
                                new SpeedBoostDecorator(new BasicPlayer(33, 17))
                        )));
                        break;
                    case 1:
                        game.setState(new PlayState(new Battlefield(
                                new ShieldDecorator(new BasicPlayer(33, 17))
                        )));
                        break;
                    case 2:
                        game.setState(new PlayState(new Battlefield(
                                new WeaponBoostDecorator(new BasicPlayer(33, 17))
                        )));
                        break;
                    case 3:
                        game.setHomeState();
                        break;
                }
                break;
        }
    }
}
