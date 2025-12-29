package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;

import java.util.List;

public class ControlsViewer extends Viewer<Controls> {
    public ControlsViewer(Controls model) {
        super(model);
    }

    @Override
    public void drawModel(GUI gui) {
        Controls model = getModel();

        gui.drawFill(model.getBackgroundColor());

        gui.drawCenteredText("CONTROLS", model.getStringColor(), model.getBackgroundColor(), 7);

        List<String> controls = model.getControls();
        for (int i = 0; i < controls.size(); i++) {
            int y = 13 + 3 * i;
            gui.drawCenteredText(controls.get(i), model.getStringColor(), model.getBackgroundColor(),y);
        }

        gui.drawCenteredText("press ESCAPE to return to the menu", model.getStringColor(), model.getBackgroundColor(),27);
    }
}
