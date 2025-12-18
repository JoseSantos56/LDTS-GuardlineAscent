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

        gui.drawCenteredText("GAME OVER PAGE", model.getStringColor(), model.getBackgroundColor(), 7);

        long finalHp = model.getFinalHp();

        gui.drawCenteredText("Final HP: " + finalHp, model.getStringColor(), model.getBackgroundColor(), 9);

        long secondsSpent = model.getTotalTime() / 1000;

        gui.drawCenteredText("Time spent: " + secondsSpent + " seconds", model.getStringColor(), model.getBackgroundColor(), 11);

        if (finalHp > 0) gui.drawCenteredText("Total points: " + 1000 * finalHp / secondsSpent + " seconds", model.getStringColor(), model.getBackgroundColor(), 13);

        gui.drawCenteredText("Press ESCAPE to return to the menu", model.getStringColor(), model.getBackgroundColor(),16);
    }
}
