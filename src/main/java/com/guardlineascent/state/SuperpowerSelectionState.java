package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.PauseController;
import com.guardlineascent.controller.SuperpowerSelectionController;
import com.guardlineascent.model.Pause;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.view.PauseViewer;
import com.guardlineascent.view.SuperpowerSelectionViewer;
import com.guardlineascent.view.Viewer;

public class SuperpowerSelectionState extends State<SuperpowerSelection> {
    public SuperpowerSelectionState(SuperpowerSelection model) {
        super(model);
    }

    @Override
    protected Viewer<SuperpowerSelection> createViewer() {
        return new SuperpowerSelectionViewer(getModel());
    }

    @Override
    protected Controller<SuperpowerSelection> createController() {
        return new SuperpowerSelectionController(getModel());
    }
}
