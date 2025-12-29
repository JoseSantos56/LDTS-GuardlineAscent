package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.*;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;
import com.guardlineascent.model.Position;

import java.util.ArrayList;
import java.util.List;

public class BulletController extends Controller<Battlefield> {
    public BulletController(Battlefield battlefield) {
        super(battlefield);
    }

    private Position getNextPosition(Bullet bullet) {
        return switch (bullet.getDirection()) {
            case UP -> bullet.getPosition().getUp();
            case DOWN -> bullet.getPosition().getDown();
            case LEFT -> bullet.getPosition().getLeft();
            case RIGHT -> bullet.getPosition().getRight();
        };
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        List<Bullet> toRemove = new ArrayList<>();

        for (Bullet b : getModel().getBullets()) {
            boolean skipBullet = false;

            if (getModel().getPlayer().getPosition().equals(b.getPosition()) && b.isFromEnemy()) {
                toRemove.add(b);
                getModel().getPlayer().takeDamage(b.getDamage());
                continue;
            }

            for (Wall w : getModel().getWalls()) {
                if (w.getPosition().equals(b.getPosition())) {
                    toRemove.add(b);
                    skipBullet = true;
                    break;
                }
            }
            if (skipBullet) {
                continue;
            }
            for (Obstacle o : getModel().getObstacles()) {
                if (o.getPosition().equals(b.getPosition())) {
                    toRemove.add(b);
                    skipBullet = true;
                    break;
                }
            }
            if (skipBullet) {
                continue;
            }
            for (Shooter s : getModel().getShooters()) {
                if (s.getPosition().equals(b.getPosition()) && !b.isFromEnemy()) {
                    toRemove.add(b);
                    if (!s.isDead()) s.takeDamage(b.getDamage());
                    skipBullet = true;
                    break;
                }
            }
            if (skipBullet) {
                continue;
            }
            for (Knight k : getModel().getKnights()) {
                if (k.getPosition().equals(b.getPosition())) {
                    toRemove.add(b);
                    if (!k.isDead()) k.takeDamage(b.getDamage());
                    skipBullet = true;
                    break;
                }
            }
            if (!skipBullet) {
                Position next = getNextPosition(b);
                b.setPosition(next);
            }
        }
        toRemove.forEach(getModel()::removeBullet);
    }
}
