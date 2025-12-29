package com.guardlineascent.model.Battlefield.Shooter;

import com.guardlineascent.model.Position;

public interface Shooter {
    int getHp();
    int getDamagePerBullet();
    void takeDamage(int amount);
    int getCooldown();
    Position getPosition();
    boolean canShoot(long time);
    boolean isDead();
}
