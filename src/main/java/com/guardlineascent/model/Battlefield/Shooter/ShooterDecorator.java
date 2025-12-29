package com.guardlineascent.model.Battlefield.Shooter;

import com.guardlineascent.model.Position;

public class ShooterDecorator implements Shooter {
    protected final Shooter decorated;
    private long lastShot = 0;

    public ShooterDecorator(Shooter shooter) {
        decorated = shooter;
    }

    public int getHp() {
        return decorated.getHp();
    }

    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet();
    }

    public int getCooldown() {
        return decorated.getCooldown();
    }

    public Position getPosition() {
        return decorated.getPosition();
    }

    public void takeDamage(int amount) {
        decorated.takeDamage(amount);
    }

    public boolean canShoot(long time) {
        if (time - lastShot >= getCooldown()) {
            lastShot = time;
            return true;
        }
        return false;
    }

    public boolean isDead() {
        return decorated.isDead();
    }
}