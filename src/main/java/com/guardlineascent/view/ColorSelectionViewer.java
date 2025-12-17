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

        gui.drawCenteredText("Color Selection Page", "#FFFFFF", "#000000", 5);

        gui.drawCenteredText("Current Value:", "#FFFFFF", "#000000", 10);

        if (!getModel().getCurrentColor().isEmpty()) gui.drawCenteredText(getModel().getCurrentColor(), "#FFFFFF", "#000000", 13);
        else gui.drawCenteredText("None", "#FFFFFF", "#000000", 13);

        gui.drawCenteredText("New Value:", "#FFFFFF", "#000000", 18);
        if (!getModel().getNewColor().isEmpty()) gui.drawCenteredText(getModel().getNewColor(), "#FFFFFF", "#000000", 21);
        else gui.drawCenteredText("None", "#FFFFFF", "#000000", 21);

        if (getModel().isShowErrorMessage()) gui.drawCenteredText("Please provide a valid hex code.", "#FFFFFF", "#000000", 27);
    }
}
