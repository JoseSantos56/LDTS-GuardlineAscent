package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Position;

import java.util.Arrays;
import java.util.List;

public class KnightController extends Controller<Battlefield> {
    public KnightController(Battlefield battlefield) {
        super(battlefield);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        Player player = getModel().getPlayer();
        Position playerPos = player.getPosition();

        List<Position> adjacentPositions = Arrays.asList(
                playerPos.getUp(),
                playerPos.getDown(),
                playerPos.getLeft(),
                playerPos.getRight(),
                playerPos.getLeft().getUp(),
                playerPos.getLeft().getDown(),
                playerPos.getRight().getUp(),
                playerPos.getRight().getDown()
        );

        for (Knight k : getModel().getKnights()) {
            if (!k.isDead()) {
                Position knightPos = k.getPosition();
                if (adjacentPositions.contains(knightPos) && k.canStrike(time)) {
                    player.takeDamage(k.getDamagePerHit());
                }
                Position newPos;
                if (knightPos.getX() > playerPos.getX()) newPos = knightPos.getLeft();
                else if (knightPos.getX() < playerPos.getX()) newPos = knightPos.getRight();
                else {
                    if (knightPos.getY() < playerPos.getY()) newPos = knightPos.getDown();
                    else newPos = knightPos.getUp();
                }
                if (getModel().isClearForKnight(newPos) && Math.abs(knightPos.getY() - playerPos.getY()) <= 10 && k.canMove(time)) {
                    k.setPosition(newPos);
                }
            }
        }
        getModel().update();
    }
}
