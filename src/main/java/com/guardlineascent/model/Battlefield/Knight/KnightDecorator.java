package com.guardlineascent.model.Battlefield.Knight;

import com.guardlineascent.model.Position;

public class KnightDecorator implements Knight {
    protected final Knight decorated;
    private long lastStrike = 0;
    private long lastMove = 0;

    public KnightDecorator(Knight knight) {
        decorated = knight;
    }

    @Override
    public int getHp() {
        return decorated.getHp();
    }

    @Override
    public int getDamagePerHit() {
        return decorated.getDamagePerHit();
    }

    @Override
    public long getCooldown() {
        return decorated.getCooldown();
    }

    @Override
    public int getSpeed() {
        return decorated.getSpeed();
    }

    @Override
    public Position getPosition() {
        return decorated.getPosition();
    }

    @Override
    public void setPosition(Position position) {
        decorated.setPosition(position);
    }

    @Override
    public void takeDamage(int amount) {
        decorated.takeDamage(amount);
    }

    @Override
    public boolean isDead() {
        return decorated.isDead();
    }

    @Override
    public boolean canStrike(long time) {
        if (time - lastStrike >= getCooldown()) {
            lastStrike = time;
            return true;
        }
        return false;
    }

    @Override
    public boolean canMove(long time) {
        if (time - lastMove >= getSpeed()) {
            lastMove = time;
            return true;
        }
        return false;
    }
}
