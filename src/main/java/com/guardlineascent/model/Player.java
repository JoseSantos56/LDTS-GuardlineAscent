package com.guardlineascent.model;

public interface Player {
    int getHp();
    int getDamagePerBullet();
    int getSpeed();
    Position getPosition();
    void setPosition(Position position);
    void takeDamage(int amount);
    long getRecoilTime();
    String getColor();
}