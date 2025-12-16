package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.GameOver;
import com.guardlineascent.model.Position;

public class GameOverViewer extends Viewer<GameOver> {
    public GameOverViewer(GameOver model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        GameOver superpowerSelection = getModel();

        gui.drawFill(superpowerSelection.getBackgroundColor());

        gui.drawText("GAME OVER PAGE", superpowerSelection.getStringColor(), superpowerSelection.getBackgroundColor(), new Position(27, 7));
    }
}
