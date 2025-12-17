package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.*;

public class BattlefieldViewer extends Viewer<Battlefield> {
    public BattlefieldViewer(Battlefield model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Battlefield model = getModel();

        gui.drawFill(model.getBackgroundColor());

        Player player = model.getPlayer();

        Viewport vp = model.getViewport();

        for (Wall w : model.getWalls()) {
            Position worldPos = w.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawWall(screenPos);
            }
        }

        for (Shooter s : model.getShooters()) {
            Position worldPos = s.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawShooter(screenPos, s.isDead());
            }
        }

        for (Knight k : model.getKnights()) {
            Position worldPos = k.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawKnight(screenPos);
            }
        }

        for (Obstacle o : model.getObstacles()) {
            Position worldPos = o.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawObstacle(screenPos);
            }
        }

        for (Bullet b : model.getBullets()) {
            Position worldPos = b.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawBullet(screenPos, b.isFromEnemy());
            }
        }

        for (Delimiter d : model.getDelimiters()) {
            Position worldPos = d.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawDelimiter(screenPos);
            }
        }

        gui.drawPlayer(vp.worldToScreen(player.getPosition()));

        gui.drawText("Health: " + player.getHp(), model.getStringColor(), model.getBackgroundColor(), new Position(54, 32));
        gui.drawText("Level: " + model.getCurrentLevel(), model.getStringColor(), model.getBackgroundColor(), new Position(54, 30));
    }
}