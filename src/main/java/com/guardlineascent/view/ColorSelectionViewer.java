package com.guardlineascent.view;

import com.googlecode.lanterna.TextColor;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Position;

public class ColorSelectionViewer extends Viewer<ColorSelection> {
    public ColorSelectionViewer(ColorSelection model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        gui.drawFill("#000000");

        gui.drawText("Color Selection Page", "#FFFFFF", "#000000", new Position(24, 5));

        gui.drawText("Current Value:", "#FFFFFF", "#000000", new Position(28, 10));

        if (!getModel().getCurrentColor().isEmpty()) gui.drawText(getModel().getCurrentColor(), "#FFFFFF", "#000000", new Position(30, 13));
        else gui.drawText("None", "#FFFFFF", "#000000", new Position(31, 13));

        gui.drawText("New Value:", "#FFFFFF", "#000000", new Position(30, 18));
        if (!getModel().getNewColor().isEmpty()) gui.drawText(getModel().getNewColor(), "#FFFFFF", "#000000", new Position(32, 21));
        else gui.drawText("None", "#FFFFFF", "#000000", new Position(32, 21));

        if (getModel().isShowErrorMessage()) gui.drawText("Please provide a valid hex code.", "#FFFFFF", "#000000", new Position(20, 27));
    }
}
