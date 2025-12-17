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

        gui.drawText("GAME OVER PAGE", model.getStringColor(), model.getBackgroundColor(), new Position(27, 7));

        gui.drawText("Final HP: " + model.getFinalHp(), model.getStringColor(), model.getBackgroundColor(), new Position(27, 9));

        gui.drawText("Time spent: " + model.getTotalTime() / 1000 + " seconds", model.getStringColor(), model.getBackgroundColor(), new Position(27, 11));

        gui.drawText("Press ESCAPE to return to the menu", model.getStringColor(), model.getBackgroundColor(), new Position(27, 13));
    }
}