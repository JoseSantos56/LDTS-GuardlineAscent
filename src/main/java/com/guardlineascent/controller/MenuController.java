package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;
//import com.guardlineascent.state.PlayState;
import com.guardlineascent.state.PlayState;
import com.guardlineascent.state.SettingsState;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu model) {
        super(model);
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
                        game.setPlayState();
                        break;
                    case 1:
                        game.setSettingsState();
                        break;
                    case 2:
                        game.setState(null);
                        break;
                }
                break;
        }
    }
}