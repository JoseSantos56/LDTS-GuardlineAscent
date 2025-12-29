package com.guardlineascent.model.Battlefield.Knight;

import com.guardlineascent.model.Position;

public interface Knight {
    int getHp();
    int getDamagePerHit();
    void takeDamage(int amount);
    long getCooldown();
    int getSpeed();
    Position getPosition();
    void setPosition(Position position);
    boolean isDead();
    boolean canStrike(long time);
    boolean canMove(long time);
}