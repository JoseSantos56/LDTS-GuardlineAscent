package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.BattlefieldBuilder;
import com.guardlineascent.model.Battlefield.Player.BasicPlayer;
import com.guardlineascent.model.Battlefield.Player.ShieldDecorator;
import com.guardlineascent.model.Battlefield.Player.SpeedBoostDecorator;
import com.guardlineascent.model.Battlefield.Player.WeaponBoostDecorator;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.state.PlayState;

import java.io.IOException;

public class SuperpowerSelectionController extends Controller<SuperpowerSelection> {
    public SuperpowerSelectionController(SuperpowerSelection model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int screenHeight) throws IOException {
        switch (action) {
            case SHUTDOWN:
                game.setState(null);
                break;
            case ARROW_UP:
                getModel().selectPreviousOption();
                break;
            case ARROW_DOWN:
                getModel().selectNextOption();
                break;
            case SELECT:
                switch (getModel().getCurrentOption()) {
                    case 0:
                        game.setState(new PlayState(new BattlefieldBuilder().build(new SpeedBoostDecorator(new BasicPlayer()), screenHeight, time)));
                        break;
                    case 1:
                        game.setState(new PlayState(new BattlefieldBuilder().build(new ShieldDecorator(new BasicPlayer()), screenHeight, time)));
                        break;
                    case 2:
                        game.setState(new PlayState(new BattlefieldBuilder().build(new WeaponBoostDecorator(new BasicPlayer()), screenHeight, time)));
                        break;
                    case 3:
                        game.setHomeState();
                        break;
                }
                break;
            default:
                break;
        }
    }
}
