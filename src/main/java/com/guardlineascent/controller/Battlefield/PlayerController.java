package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Battlefield.Bullet;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.Battlefield.Player.ShieldUser;
import com.guardlineascent.model.Battlefield.Viewport;

import com.guardlineascent.model.Battlefield.Direction;

public class PlayerController extends Controller<Battlefield> {
    private long lastMovement = 0;
    private long lastShot = 0;

    public PlayerController(Battlefield battlefield) {
        super(battlefield);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {

        Player player = getModel().getPlayer();
        Position position = player.getPosition();

        if (position.equals(getModel().getGem().getPosition())) {
            getModel().won();
        } else {
            Position newPos;

            switch (action) {
                case ACTIVATE:
                    if (getModel().getPlayer() instanceof ShieldUser shieldUser) {
                        shieldUser.changeShield();
                    }
                    break;
                case SHOOT_UP:
                    if (time - lastShot >= player.getCooldown()) {
                        getModel().addBullet(new Bullet(position, Direction.UP, player.getDamagePerBullet(), false));
                        lastShot = time;
                    }
                    break;
                case SHOOT_DOWN:
                    if (time - lastShot >= player.getCooldown()) {
                        getModel().addBullet(new Bullet(position, Direction.DOWN, player.getDamagePerBullet(), false));
                        lastShot = time;
                    }
                    break;
                case SHOOT_LEFT:
                    if (time - lastShot >= player.getCooldown()) {
                        getModel().addBullet(new Bullet(position, Direction.LEFT, player.getDamagePerBullet(), false));
                        lastShot = time;
                    }
                    break;
                case SHOOT_RIGHT:
                    if (time - lastShot >= player.getCooldown()) {
                        getModel().addBullet(new Bullet(position, Direction.RIGHT, player.getDamagePerBullet(), false));
                        lastShot = time;
                    }
                    break;
                case ARROW_UP:
                    if (time - lastMovement >= player.getSpeed()) {
                        newPos = position.getUp();
                        if (getModel().isClearForPlayer(newPos)) {
                            player.setPosition(newPos);
                            lastMovement = time;
                            Viewport vp = getModel().getViewport();
                            if (
                                    (vp.getMapHeight() - position.getY() > vp.getScreenHeight() / 2) &&
                                            (position.getY() > (vp.getScreenHeight() / 2) + 1 || vp.getOffset() < vp.getMapHeight() - vp.getScreenHeight())
                            ) vp.incrementOffset();
                        }
                    }
                    break;
                case ARROW_DOWN:
                    if (time - lastMovement >= player.getSpeed()) {
                        newPos = position.getDown();
                        if (getModel().isClearForPlayer(newPos)) {
                            player.setPosition(newPos);
                            lastMovement = time;
                            Viewport vp = getModel().getViewport();
                            if (
                                    (vp.getMapHeight() - position.getY() > (vp.getScreenHeight() / 2) + 1 || vp.getOffset() > 0) &&
                                            (position.getY() > vp.getScreenHeight() / 2)
                            ) vp.decrementOffset();
                        }
                    }
                    break;
                case ARROW_RIGHT:
                    if (time - lastMovement >= player.getSpeed()) {
                        newPos = position.getRight();
                        if (getModel().isClearForPlayer(newPos)) {
                            player.setPosition(newPos);
                            lastMovement = time;
                        }
                    }
                    break;
                case ARROW_LEFT:
                    if (time - lastMovement >= player.getSpeed()) {
                        newPos = position.getLeft();
                        if (getModel().isClearForPlayer(newPos)) {
                            player.setPosition(newPos);
                            lastMovement = time;
                        }
                    }
                    break;
                default:
                    break;
            }
            getModel().update();
        }
    }
}