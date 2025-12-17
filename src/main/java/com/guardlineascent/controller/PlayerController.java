package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.ShieldUser;
import com.guardlineascent.view.Viewport;

public class PlayerController extends Controller<Battlefield> {
    private long lastMovement;
    public PlayerController(Battlefield battlefield) {
        super(battlefield);

        lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {

        Player player = getModel().getPlayer();
        Position position = player.getPosition();
        Position newPos;

        switch (action) {
            case ACTIVATE:
                if (getModel().getPlayer() instanceof ShieldUser shieldUser) {
                    shieldUser.changeShield();
                }
                break;
            case ARROW_UP:
                if (time - lastMovement > player.getSpeed()) {
                    newPos = position.getUp();
                    if (getModel().isClear(newPos)) {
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
                if (time - lastMovement > player.getSpeed()) {
                    newPos = position.getDown();
                    if (getModel().isClear(newPos)) {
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
                if (time - lastMovement > player.getSpeed()) {
                    newPos = position.getRight();
                    if (getModel().isClear(newPos)) {
                        player.setPosition(newPos);
                        lastMovement = time;
                    }
                }
                break;
            case ARROW_LEFT:
                if (time - lastMovement > player.getSpeed()) {
                    newPos = position.getLeft();
                    if (getModel().isClear(newPos)) {
                        player.setPosition(newPos);
                        lastMovement = time;
                    }
                }
                break;
        }
        getModel().updatePlayer(player);
    }
}