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

        for (Obstacle o : model.getObstacles()) {
            Position worldPos = o.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawObstacle(screenPos);
            }
        }

        for (Delimiter d : model.getDelimiters()) {
            Position worldPos = d.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawDelimiter(screenPos);
            }
        }

        for (Knight k : model.getKnights()) {
            Position worldPos = k.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawKnight(screenPos, k.isDead());
            }
        }

        Position worldGemPos = model.getGem().getPosition();
        if (vp.isVisible(worldGemPos)) {
            Position screenGemPos = vp.worldToScreen(worldGemPos);
            gui.drawGem(screenGemPos);
        }

        gui.drawPlayer(vp.worldToScreen(player.getPosition()));

        for (Bullet b : model.getBullets()) {
            Position worldPos = b.getPosition();
            if (vp.isVisible(worldPos)) {
                Position screenPos = vp.worldToScreen(worldPos);
                gui.drawBullet(screenPos, b.isFromEnemy());
            }
        }

        if (model.hasShield() && model.getShieldHp() > 0) gui.drawText("Shield: " + model.getShieldHp(), model.getShieldHp() < 136 ? "#FF0000" : model.getStringColor(), model.getBackgroundColor(), new Position(54, 28));
        gui.drawText("Health: " + player.getHp(), player.getHp() < 100 ? "#FF0000" : model.getStringColor(), model.getBackgroundColor(), new Position(54, 30));
        gui.drawText("Level: " + model.getCurrentLevel(), model.getStringColor(), model.getBackgroundColor(), new Position(54, 32));
    }
}