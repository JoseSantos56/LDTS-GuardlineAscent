package com.guardlineascent.state;

import com.guardlineascent.controller.ControlsController;
import com.guardlineascent.model.Controls;
import com.guardlineascent.view.ControlsViewer;

public class ControlsState extends State<Controls> {
    public ControlsState(Controls model) {
        super(
                model,
                new ControlsViewer(model),
                new ControlsController(model)
        );
    }
}
