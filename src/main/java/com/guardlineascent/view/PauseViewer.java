package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Pause;
import com.guardlineascent.model.Pause;
import com.guardlineascent.model.Position;

import java.util.List;

public class PauseViewer extends Viewer<Pause> {
    public PauseViewer(Pause model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Pause superpowerSelection = getModel();

        gui.drawFill(superpowerSelection.getBackgroundColor());

        gui.drawCenteredText("PAUSE PAGE", superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), 10);

        List<String> options = superpowerSelection.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 17 + 3 * i;
            if(i == superpowerSelection.getCurrentOption()){
                gui.drawCenteredText(options.get(i), superpowerSelection.getHighlightColor(), superpowerSelection.getBackgroundColor(), y);
            }
            else{
                gui.drawCenteredText(options.get(i), superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), y);
            }
        }
    }
}
