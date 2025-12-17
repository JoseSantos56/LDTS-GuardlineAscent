package com.guardlineascent.model;

public class KnightDecorator implements Knight {
    protected final Knight decorated;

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
}
