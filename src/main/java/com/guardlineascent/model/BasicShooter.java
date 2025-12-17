package com.guardlineascent.model;

public class BasicShooter extends Element implements Shooter {
    private int hp;
    private int damagePerBullet;
    private long cooldown;

    public BasicShooter(int x, int y) {
        super(x, y);
        hp = 400;
        damagePerBullet = 27;
        cooldown = 2000;
    }

    public int getHp() {
        return hp;
    }

    public int getDamagePerBullet() {
        return damagePerBullet;
    }

    public long getCooldown() {
        return cooldown;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }
}