package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;
import com.guardlineascent.state.PlayState;

import static com.guardlineascent.gui.GUI.ACTION.UP;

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
            case UP:
                getModel().selectPreviousOption();
                break;
            case DOWN:
                getModel().selectNextOption();
                break;
            case SELECT:
                switch (getModel().getCurrentOption()) {
                    case 0:
                        game.setState(new PlayState());
                        break;
//                    case 1:
                    case 2:
                        game.setState(null);
                        break;
                }
                break;
        }
    }
}