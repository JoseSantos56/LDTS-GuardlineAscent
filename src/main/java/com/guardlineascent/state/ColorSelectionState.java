package com.guardlineascent.state;

import com.guardlineascent.controller.ColorSelectionController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.view.ColorSelectionViewer;
import com.guardlineascent.view.Viewer;

public class ColorSelectionState extends State<ColorSelection> {
    public ColorSelectionState(ColorSelection model) {
        super(model);
    }

    @Override
    protected Viewer<ColorSelection> createViewer() {
        return new ColorSelectionViewer(getModel());
    }

    @Override
    protected Controller<ColorSelection> createController() {
        return new ColorSelectionController(getModel());
    }
}
