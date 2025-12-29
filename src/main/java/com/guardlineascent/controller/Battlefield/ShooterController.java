package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Battlefield.Bullet;
import com.guardlineascent.model.Battlefield.Direction;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;

public class ShooterController extends Controller<Battlefield> {
    public ShooterController(Battlefield battlefield) {
        super(battlefield);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        for (Shooter s : getModel().getShooters()) {
            Position position = s.getPosition();
            if (!s.isDead() && Math.abs(position.getY() - getModel().getPlayer().getPosition().getY()) <= 10 && s.canShoot(time)) {
                getModel().addBullet(new Bullet(position, position.getX() == 0 ? Direction.RIGHT : Direction.LEFT, s.getDamagePerBullet(), true));
            }
        }
        getModel().update();
    }
}