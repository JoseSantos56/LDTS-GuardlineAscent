package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.ShieldUser;
import com.guardlineascent.view.Viewport;

public class PlayerController extends Controller<Battlefield> {
    public PlayerController(Battlefield battlefield) {
        super(battlefield);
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
                newPos = position.getUp(player.getSpeed());
                if (getModel().isClear(newPos)) {
                    player.setPosition(newPos);
                    Viewport vp = getModel().getViewport();
                    if (
                            (vp.getMapHeight() - position.getY() > vp.getScreenHeight() / 2) &&
                                    (position.getY() > vp.getScreenHeight() / 2 || vp.getOffset() < vp.getMapHeight() - vp.getScreenHeight())
                    ) vp.incrementOffset();
                }
                break;
            case ARROW_DOWN:
                newPos = position.getDown(player.getSpeed());
                if (getModel().isClear(newPos)) {
                    player.setPosition(newPos);
                    Viewport vp = getModel().getViewport();
                    if (
                            (vp.getMapHeight() - position.getY() > vp.getScreenHeight() / 2 || vp.getOffset() > 0) &&
                                    (position.getY() > vp.getScreenHeight() / 2)
                    ) vp.decrementOffset();
                }
                break;
            case ARROW_RIGHT:
                newPos = position.getRight(player.getSpeed());
                if (getModel().isClear(newPos)) player.setPosition(newPos);
                break;
            case ARROW_LEFT:
                newPos = position.getLeft(player.getSpeed());
                if (getModel().isClear(newPos)) player.setPosition(newPos);
                break;
        }

        getModel().updatePlayer(player);

    }
}