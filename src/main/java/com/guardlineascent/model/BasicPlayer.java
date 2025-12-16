package com.guardlineascent.model;

public class BasicPlayer extends Element implements Player {
    private int hp;
    private int damagePerBullet;
    private int speed;
    private long recoilTime;

    public BasicPlayer(int x, int y) {
        super(x, y);
        hp = 400;
        damagePerBullet = 27;
        speed = 1;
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

    public long getRecoilTime() {
        return recoilTime;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }
}
