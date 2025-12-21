package com.guardlineascent.model;

public class BasicPlayer extends Element implements Player {
    private int hp;
    private int damagePerBullet;
    private int speed;
    private int cooldown;

    public BasicPlayer() {
        super(33, 66);
        hp = 21200;
        damagePerBullet = 960;
        speed = 180;
        cooldown = 1200;
    }

    public int getHp() {
        return hp;
    }

    public int getDamagePerBullet() {
        return damagePerBullet;
    }

    public int getSpeed() {
        return speed;
    }

    public long getCooldown() {
        return cooldown;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public boolean isDead() {
        return hp == 0;
    }
}