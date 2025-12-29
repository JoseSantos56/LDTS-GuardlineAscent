package com.guardlineascent.model.Battlefield.Player;

import com.guardlineascent.model.Position;

public interface Player {
    int getHp();
    int getDamagePerBullet();
    int getSpeed();
    Position getPosition();
    void setPosition(Position position);
    void takeDamage(int amount);
    long getCooldown();
    boolean isDead();
}