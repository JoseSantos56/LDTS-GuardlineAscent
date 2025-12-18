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

        long finalHp = model.getFinalHp();

        long secondsSpent = model.getTotalTime() / 1000;

        gui.drawCenteredText("time spent: " + secondsSpent / 60 + " min " + secondsSpent % 60 + " sec", model.getStringColor(), model.getBackgroundColor(), 12);

        if (finalHp > 0) {
            gui.drawCenteredText("you WON!", model.getStringColor(), model.getBackgroundColor(), 6);
            gui.drawCenteredText("final hp: " + finalHp, model.getStringColor(), model.getBackgroundColor(), 15);
            gui.drawCenteredText("total points: " + 1000 * finalHp / secondsSpent, model.getStringColor(), model.getBackgroundColor(), 19);
        } else {
            gui.drawCenteredText("GAME OVER", model.getStringColor(), model.getBackgroundColor(), 6);
            gui.drawCenteredText("better luck next time :)", model.getStringColor(), model.getBackgroundColor(), 16);
        }

        gui.drawCenteredText("press ESCAPE to return to the menu", model.getStringColor(), model.getBackgroundColor(),27);
    }
}