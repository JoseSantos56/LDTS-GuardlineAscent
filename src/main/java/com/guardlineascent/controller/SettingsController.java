package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Settings;
import com.guardlineascent.state.ColorSelectionState;

import static com.guardlineascent.model.Customizable.TYPE;

public class SettingsController extends Controller<Settings> {
    private Menu homeStateModel;
    public SettingsController(Settings model, Menu homeStateModel) {
        super(model);
        this.homeStateModel = homeStateModel;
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
                        game.setState(new ColorSelectionState(new ColorSelection(homeStateModel.getBackgroundColor()), homeStateModel, TYPE.BACKGROUND));
                        break;
                    case 1:
                        game.setState(new ColorSelectionState(new ColorSelection(homeStateModel.getBackgroundColor()), homeStateModel, TYPE.STRING));
                        break;
                    case 2:
                        game.setState(new ColorSelectionState(new ColorSelection(homeStateModel.getBackgroundColor()), homeStateModel, TYPE.HIGHLIGHT));
                        break;
                    case 3:
                        game.setState(new ColorSelectionState(new ColorSelection(getModel().getBackgroundColor()), getModel(), TYPE.BACKGROUND));
                        break;
                    case 4:
                        game.setState(new ColorSelectionState(new ColorSelection(getModel().getBackgroundColor()), getModel(), TYPE.STRING));
                        break;
                    case 5:
                        game.setState(new ColorSelectionState(new ColorSelection(getModel().getBackgroundColor()), getModel(), TYPE.HIGHLIGHT));
                        break;
                    case 6:
                        game.setHomeState();
                        getModel().setCurrentOption(0);
                        break;
                }
                break;
            default:
                break;
        }
    }
}
