package com.guardlineascent.model.Battlefield.Knight;

import com.guardlineascent.model.Battlefield.Element;

public class BasicKnight extends Element implements Knight {
    private int hp;
    private int damagePerHit;
    private long cooldown;
    private int speed;
    private long lastStrike;
    private long lastMove;

    public BasicKnight(int x, int y) {
        super(x, y);
        hp = 240;
        damagePerHit = 32;
        cooldown = 2400;
        speed = 480;
    }

    public int getHp() {
        return hp;
    }

    public int getDamagePerHit() {
        return damagePerHit;
    }

    public long getCooldown() {
        return cooldown;
    }

    public int getSpeed() {
        return speed;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public boolean isDead() {
        return hp == 0;
    }

    public boolean canStrike(long time) {
        if (time - lastStrike >= cooldown) {
            lastStrike = time;
            return true;
        }
        return false;
    }

    public boolean canMove(long time) {
        if (time - lastMove >= speed) {
            lastMove = time;
            return true;
        }
        return false;
    }
}