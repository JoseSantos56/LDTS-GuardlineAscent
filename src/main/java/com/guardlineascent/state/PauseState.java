package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.controller.PauseController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Pause;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.PauseViewer;
import com.guardlineascent.view.Viewer;

public class PauseState extends State<Pause> {
    public PauseState(Pause model) {
        super(model);
    }

    @Override
    protected Viewer<Pause> createViewer() {
        return new PauseViewer(getModel());
    }

    @Override
    protected Controller<Pause> createController() {
        return new PauseController(getModel());
    }
}
