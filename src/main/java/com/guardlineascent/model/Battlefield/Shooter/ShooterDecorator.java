package com.guardlineascent.model.Battlefield.Shooter;

import com.guardlineascent.model.Position;

public class ShooterDecorator implements Shooter {
    protected final Shooter decorated;
    private long lastShot = 0;

    public ShooterDecorator(Shooter shooter) {
        decorated = shooter;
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
    public int getCooldown() {
        return decorated.getCooldown();
    }

    @Override
    public Position getPosition() {
        return decorated.getPosition();
    }

    @Override
    public void takeDamage(int amount) {
        decorated.takeDamage(amount);
    }

    @Override
    public boolean canShoot(long time) {
        if (time - lastShot >= getCooldown()) {
            lastShot = time;
            return true;
        }
        return false;
    }

    @Override
    public boolean isDead() {
        return decorated.isDead();
    }
}