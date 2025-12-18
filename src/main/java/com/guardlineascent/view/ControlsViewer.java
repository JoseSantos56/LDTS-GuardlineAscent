package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Controls;
import java.util.List;


public class ControlsViewer extends Viewer<Controls> {
    public ControlsViewer(Controls model) {
        super(model);
    }
    @Override
    public void drawModel(GUI gui){
        gui.drawFill("#000000");

        gui.drawTextCentered("GAME CONTROLS", "#FFDD00", "#000000", 5);

        List<String> instructions = getModel().getInstructions();
        for (int i = 0; i < instructions.size(); i++) {
            gui.drawTextCentered(instructions.get(i),"#FFFFFF", "#000000", 10 + (i *2));
        }

        gui.drawTextCentered("PRESS ESCAPE TO RETURN", "#AAAAAA", "#000000", 25);
    }
}
