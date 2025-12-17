package com.guardlineascent.model;

public interface Shooter {
    int getHp();
    int getDamagePerBullet();
    void takeDamage(int amount);
    long getCooldown();
    Position getPosition();
    boolean canShoot(long time);
    boolean isDead();
}
