package com.guardlineascent.state;

import com.guardlineascent.controller.SuperpowerSelectionController;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.view.SuperpowerSelectionViewer;

public class SuperpowerSelectionState extends State<SuperpowerSelection> {
    public SuperpowerSelectionState(SuperpowerSelection model) {
        super(
                model,
                new SuperpowerSelectionViewer(model),
                new SuperpowerSelectionController(model)
        );
    }
}
