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

        gui.drawCenteredText("COLOR SELECTION", "#FFFFFF", "#000000", 4);

        gui.drawCenteredText("current value:", "#FFFFFF", "#000000", 11);

        if (!getModel().getCurrentColor().isEmpty()) gui.drawCenteredText(getModel().getCurrentColor(), "#FFFFFF", "#000000", 14);
        else gui.drawCenteredText("none", "#FFFFFF", "#000000", 14);

        gui.drawCenteredText("new value:", "#FFFFFF", "#000000", 19);
        if (!getModel().getNewColor().isEmpty()) gui.drawCenteredText(getModel().getNewColor(), "#FFFFFF", "#000000", 22);
        else gui.drawCenteredText("none", "#FFFFFF", "#000000", 22);

        if (getModel().isShowErrorMessage()) gui.drawCenteredText("please provide a valid hex code.", "#FFFFFF", "#000000", 27);
    }
}
