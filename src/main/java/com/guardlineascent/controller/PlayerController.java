package com.guardlineascent.controller;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.ShieldUser;

public class PlayerController extends Controller<Battlefield> {
    public PlayerController(Battlefield battlefield) {
        super(battlefield);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time) {

        Player player = getModel().getPlayer();
        Position position = player.getPosition();

        switch (action) {
            case ACTIVATE:
                if (getModel().getPlayer() instanceof ShieldUser shieldUser) {
                    shieldUser.changeShield();
                }
                break;
            case PLAY_UP:
                if (getModel().isClear(position)) player.setPosition(position.getUp());
                break;
            case PLAY_DOWN:
                if (getModel().isClear(position)) player.setPosition(position.getDown());
                break;
            case RIGHT:
                if (getModel().isClear(position)) player.setPosition(position.getRight());
                break;
            case LEFT:
                if (getModel().isClear(position)) player.setPosition(position.getLeft());
                break;
        }

        getModel().updatePlayer(player);

    }
}