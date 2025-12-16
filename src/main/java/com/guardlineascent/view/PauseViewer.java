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

        gui.drawText("PAUSE PAGE", superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), new Position(27, 7));

        List<String> options = superpowerSelection.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 12 + 3 * i;
            if(i == superpowerSelection.getCurrentOption()){
                gui.drawText(options.get(i), superpowerSelection.getHighlightColor(), superpowerSelection.getBackgroundColor(), new Position(24, y));
            }
            else{
                gui.drawText(options.get(i), superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), new Position(24, y));
            }
        }
    }
}
