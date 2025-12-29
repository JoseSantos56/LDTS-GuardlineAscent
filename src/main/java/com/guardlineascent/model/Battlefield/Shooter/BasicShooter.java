package com.guardlineascent.model.Battlefield.Shooter;

import com.guardlineascent.model.Battlefield.Element;

public class BasicShooter extends Element implements Shooter {
    private int hp = 240;
    private int damagePerBullet = 44;
    private int cooldown = 2800;
    private long lastShot = 0;

    public BasicShooter(int x, int y) {
        super(x, y);
    }

    @Override
    public int getHp() {
        return hp;
    }

    @Override
    public int getDamagePerBullet() {
        return damagePerBullet;
    }

    @Override
    public int getCooldown() {
        return cooldown;
    }

    @Override
    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    @Override
    public boolean canShoot(long time) {
        if (time - lastShot >= cooldown) {
            lastShot = time;
            return true;
        }
        return false;
    }

    @Override
    public boolean isDead() {
        return hp == 0;
    }
}