package com.guardlineascent.model;

public class PlayerDecorator implements Player {
    protected final Player decorated;

    public PlayerDecorator(Player player) {
        decorated = player;
    }

    public int getHp() {
        return decorated.getHp();
    }

    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet();
    }

    public int getSpeed() {
        return decorated.getSpeed();
    }

    public long getRecoilTime() {
        return decorated.getRecoilTime();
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

    public String getColor() {
        return decorated.getColor();
    }
}
