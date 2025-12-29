package com.guardlineascent.model.Battlefield.Player;

import com.guardlineascent.model.Position;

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

    public long getCooldown() {
        return decorated.getCooldown();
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
