package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.*;

public class ShooterController extends Controller<Battlefield> {
    public ShooterController(Battlefield battlefield) {
        super(battlefield);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        for (Shooter s : getModel().getShooters()) {
            Position position = s.getPosition();
            if (s.canShoot(time) && !s.isDead()) {
                getModel().addBullet(new Bullet(position, position.getX() == 0 ? Direction.RIGHT : Direction.LEFT, s.getDamagePerBullet(), true));
            }
        }
        getModel().update();
    }
}