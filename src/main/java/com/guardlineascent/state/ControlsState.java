package com.guardlineascent.state;

import com.guardlineascent.controller.ColorSelectionController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.ControlsController;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Controls;
import com.guardlineascent.view.ColorSelectionViewer;
import com.guardlineascent.view.ControlsViewer;
import com.guardlineascent.view.Viewer;

public class ControlsState extends State<Controls> {
    public ControlsState(Controls model) {
        super(model);
    }

    @Override
    protected Viewer<Controls> createViewer() {
        return new ControlsViewer(getModel());
    }

    @Override
    protected Controller<Controls> createController() {
        return new ControlsController(getModel());
    }
}
