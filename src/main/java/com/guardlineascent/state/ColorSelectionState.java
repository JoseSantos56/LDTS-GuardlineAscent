package com.guardlineascent.state;

import com.guardlineascent.controller.ColorSelectionController;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Customizable;
import com.guardlineascent.view.ColorSelectionViewer;
import com.guardlineascent.model.Customizable.TYPE;

public class ColorSelectionState extends State<ColorSelection> {
    public ColorSelectionState(ColorSelection colorSelectionModel, Customizable changingModel, TYPE type) {
        super(
                colorSelectionModel,
                new ColorSelectionViewer(colorSelectionModel),
                new ColorSelectionController(colorSelectionModel, changingModel, type)
        );
    }
}
