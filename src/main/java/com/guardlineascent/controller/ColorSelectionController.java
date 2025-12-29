package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Customizable;
import com.guardlineascent.model.Customizable.TYPE;

import java.util.Locale;

public class ColorSelectionController extends Controller<ColorSelection> {
    private Customizable changingModel;
    private TYPE type;

    public ColorSelectionController(ColorSelection model, Customizable changingModel, TYPE type) {
        super(model);
        this.changingModel = changingModel;
        this.type = type;
    }

    private boolean isValidColor(String color) {
        return !(color.length() < 6);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        String newColor = getModel().getNewColor();
        if (c != null) {
            if (newColor.length() < 6) {
                getModel().setNewColor(
                        newColor.concat(String.valueOf(c).toUpperCase(Locale.ROOT))
                );
                getModel().setShowErrorMessage(false);
            }
        } else {
            switch (action) {
                case SHUTDOWN:
                    game.setState(null);
                    break;
                case ESCAPE:
                    game.setSettingsState();
                    break;
                case BACK:
                    if (!newColor.isEmpty()) {
                        getModel().setNewColor(newColor.substring(0, newColor.length() - 1));
                        getModel().setShowErrorMessage(false);
                    }
                    break;
                case SELECT:
                    if (isValidColor(newColor)) {
                        String symbol = "#";
                        String finalColor = symbol.concat(newColor);
                        switch (type) {
                            case BACKGROUND:
                                changingModel.setBackgroundColor(finalColor);
                                break;
                            case STRING:
                                changingModel.setStringColor(finalColor);
                                break;
                            case HIGHLIGHT:
                                changingModel.setHighlightColor(finalColor);
                                break;
                        }
                        game.setSettingsState();
                    } else {
                        getModel().setShowErrorMessage(true);
                    }
                    break;
                default:
                    break;
            }
        }
    }
}