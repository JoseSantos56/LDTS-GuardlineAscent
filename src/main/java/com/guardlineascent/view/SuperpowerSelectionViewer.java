package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.SuperpowerSelection;
import com.guardlineascent.model.SuperpowerSelection;

import java.util.List;

public class SuperpowerSelectionViewer extends Viewer<SuperpowerSelection> {
    public SuperpowerSelectionViewer(SuperpowerSelection model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        SuperpowerSelection superpowerSelection = getModel();

        gui.drawFill(superpowerSelection.getBackgroundColor());

        gui.drawCenteredText("SUPERPOWER SELECTION", superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), 7);

        List<String> options = superpowerSelection.getOptions();
        for (int i =  0; i < options.size() - 1; i++){
            int y = 14 + 3 * i;
            if(i == superpowerSelection.getCurrentOption()){
                gui.drawCenteredText(options.get(i), superpowerSelection.getHighlightColor(), superpowerSelection.getBackgroundColor(), y);
            }
            else{
                gui.drawCenteredText(options.get(i), superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), y);
            }
        }
        if(3 == superpowerSelection.getCurrentOption()){
            gui.drawCenteredText(options.get(3), superpowerSelection.getHighlightColor(), superpowerSelection.getBackgroundColor(), 27);
        }
        else{
            gui.drawCenteredText(options.get(3), superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), 27);
        }
    }
}
