package com.guardlineascent.model.Battlefield.Player;

import com.guardlineascent.model.Battlefield.Element;

public class BasicPlayer extends Element implements Player {
    private int hp;
    private int damagePerBullet;
    private int speed;
    private int cooldown;

    public BasicPlayer() {
        super(31, 66);
        hp = 1200;
        damagePerBullet = 96;
        speed = 200;
        cooldown = 1000;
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