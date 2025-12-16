package com.guardlineascent.state;

import com.guardlineascent.controller.PauseController;
import com.guardlineascent.model.Pause;
import com.guardlineascent.view.PauseViewer;

public class PauseState extends State<Pause> {
    public PauseState(Pause model) {
        super(
                model,
                new PauseViewer(model),
                new PauseController(model)
        );
    }
}
