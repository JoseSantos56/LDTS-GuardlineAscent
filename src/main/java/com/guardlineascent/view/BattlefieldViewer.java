package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.*;

public class BattlefieldViewer extends Viewer<Battlefield> {
    public BattlefieldViewer(Battlefield model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Battlefield model = getModel();
        Player player = model.getPlayer();

        Viewport vp = model.getViewport();

        gui.drawPlayer(player.getColor(), vp.worldToScreen(player.getPosition()));

        for (Wall w : model.getWalls()) {
            Position worldPos = w.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawWall(screenPos);
            }
        }

        for (Obstacle o : model.getObstacles()) {
            Position worldPos = o.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawObstacle(screenPos);
            }
        }

        gui.drawText("Health: " + player.getHp(), model.getStringColor(), model.getBackgroundColor(), new Position(54, 32));
        gui.drawText("Level: " + model.getCurrentLevel(), model.getStringColor(), model.getBackgroundColor(), new Position(54, 30));
    }
}