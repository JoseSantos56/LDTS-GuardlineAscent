package com.guardlineascent.state;

import com.guardlineascent.controller.ColorSelectionController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.GameOverController;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.GameOver;
import com.guardlineascent.view.ColorSelectionViewer;
import com.guardlineascent.view.GameOverViewer;
import com.guardlineascent.view.Viewer;

public class GameOverState extends State<GameOver> {
    public GameOverState(GameOver model) {
        super(model);
    }

    @Override
    protected Viewer<GameOver> createViewer() {
        return new GameOverViewer(getModel());
    }

    @Override
    protected Controller<GameOver> createController() {
        return new GameOverController(getModel());
    }
}