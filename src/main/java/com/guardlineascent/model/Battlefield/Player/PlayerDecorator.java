package com.guardlineascent.model.Battlefield.Player;

import com.guardlineascent.model.Position;

public class PlayerDecorator implements Player {
    protected final Player decorated;

    public PlayerDecorator(Player player) {
        decorated = player;
    }

    @Override
    public int getHp() {
        return decorated.getHp();
    }

    @Override
    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet();
    }

    @Override
    public int getSpeed() {
        return decorated.getSpeed();
    }

    @Override
    public long getCooldown() {
        return decorated.getCooldown();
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
}
