package com.guardlineascent.model;

public class BasicPlayer extends Element implements Player {
    private int hp;
    private int damagePerBullet;
    private int speed;
    private long cooldown;

    public BasicPlayer() {
        super(27, 46);
        hp = 400;
        damagePerBullet = 27;
        speed = 180;
        cooldown = 2000;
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
}