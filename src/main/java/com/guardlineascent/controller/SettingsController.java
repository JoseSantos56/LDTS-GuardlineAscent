package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Settings;

public class SettingsController extends Controller<Settings> {
    private Menu homeStateModel;
    private Battlefield playStateModel;
    public SettingsController(Settings model, Menu homeStateModel, Battlefield playStateModel) {
        super(model);
        this.homeStateModel = homeStateModel;
        this.playStateModel = playStateModel;
    }

    @Override
    public void step(Game game, GUI.ACTION action) {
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
                        homeStateModel.setBackgroundColor("#0000FF");
                        break;
                    case 3:
                        playStateModel.setPlayerColor("#00FF00");
                        break;
                    case 7:
                        game.setHomeState();
                        break;
                }
                break;
        }
    }
}
