package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.GameOver;
import com.guardlineascent.model.Position;

public class GameOverViewer extends Viewer<GameOver> {
    public GameOverViewer(GameOver model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        GameOver model = getModel();

        gui.drawFill(model.getBackgroundColor());

        gui.drawTextCentered("GAME OVER PAGE", model.getStringColor(), model.getBackgroundColor(), 7);

        gui.drawTextCentered("Final HP: " + model.getFinalHp(), model.getStringColor(), model.getBackgroundColor(), 9);

        gui.drawTextCentered("Time spent: " + model.getTotalTime() / 1000 + " seconds", model.getStringColor(), model.getBackgroundColor(), 11);

        gui.drawTextCentered("Press ESCAPE to return to the menu", model.getStringColor(), model.getBackgroundColor(),13);
    }
}