package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Controls;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.state.ControlsState;
import com.guardlineascent.state.PlayState;
import com.guardlineascent.state.SuperpowerSelectionState;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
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
                        game.setState(new SuperpowerSelectionState(new SuperpowerSelection()));
                        break;
                    case 1:
                        game.setState(new ControlsState(new Controls()));
                        break;
                    case 2:
                        game.setSettingsState();
                        break;
                    case 3:
                        game.setState(null);
                        break;
                }
                break;
        }
    }
}