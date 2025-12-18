package com.guardlineascent.model;

public class BasicShooter extends Element implements Shooter {
    private int hp = 600;
    private int damagePerBullet = 36;
    private int cooldown = 2420;
    private long lastShot = 0;

    public BasicShooter(int x, int y) {
        super(x, y);
    }

    public int getHp() {
        return hp;
    }

    public int getDamagePerBullet() {
        return damagePerBullet;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public boolean canShoot(long time) {
        if (time - lastShot >= cooldown) {
            lastShot = time;
            return true;
        }
        return false;
    }

    public boolean isDead() {
        return hp == 0;
    }
}