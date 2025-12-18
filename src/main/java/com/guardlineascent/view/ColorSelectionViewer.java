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

        gui.drawTextCentered("Color Selection Page", "#FFFFFF", "#000000", 5);

        gui.drawTextCentered("Current Value:", "#FFFFFF", "#000000", 10);

        if (!getModel().getCurrentColor().isEmpty()) gui.drawTextCentered(getModel().getCurrentColor(), "#FFFFFF", "#000000", 13);
        else gui.drawTextCentered("None", "#FFFFFF", "#000000", 13);

        gui.drawTextCentered("New Value:", "#FFFFFF", "#000000", 18);
        if (!getModel().getNewColor().isEmpty()) gui.drawTextCentered(getModel().getNewColor(), "#FFFFFF", "#000000", 21);
        else gui.drawTextCentered("None", "#FFFFFF", "#000000", 21);

        if (getModel().isShowErrorMessage()) gui.drawTextCentered("Please provide a valid hex code.", "#FFFFFF", "#000000", 27);
    }
}
