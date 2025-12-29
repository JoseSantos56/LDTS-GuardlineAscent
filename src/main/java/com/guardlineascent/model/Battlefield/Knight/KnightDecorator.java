package com.guardlineascent.model.Battlefield.Knight;

import com.guardlineascent.model.Position;

public class KnightDecorator implements Knight {
    protected final Knight decorated;
    private long lastStrike = 0;
    private long lastMove = 0;

    public KnightDecorator(Knight knight) {
        decorated = knight;
    }

    public int getHp() {
        return decorated.getHp();
    }

    public int getDamagePerHit() {
        return decorated.getDamagePerHit();
    }

    public long getCooldown() {
        return decorated.getCooldown();
    }

    public int getSpeed() {
        return decorated.getSpeed();
    }

    public Position getPosition() {
        return decorated.getPosition();
    }

    public void setPosition(Position position) {
        decorated.setPosition(position);
    }

    public void takeDamage(int amount) {
        decorated.takeDamage(amount);
    }

    public boolean isDead() {
        return decorated.isDead();
    }

    public boolean canStrike(long time) {
        if (time - lastStrike >= getCooldown()) {
            lastStrike = time;
            return true;
        }
        return false;
    }

    public boolean canMove(long time) {
        if (time - lastMove >= getSpeed()) {
            lastMove = time;
            return true;
        }
        return false;
    }
}
