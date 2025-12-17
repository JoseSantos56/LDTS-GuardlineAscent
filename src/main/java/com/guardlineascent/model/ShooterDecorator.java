package com.guardlineascent.model;

public class ShooterDecorator implements Shooter {
    protected final Shooter decorated;

    public ShooterDecorator(Shooter shooter) {
        decorated = shooter;
    }

    public int getHp() {
        return decorated.getHp();
    }

    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet();
    }

    public long getCooldown() {
        return decorated.getCooldown();
    }

    public Position getPosition() {
        return decorated.getPosition();
    }

    public void takeDamage(int amount) {
        decorated.takeDamage(amount);
    }

    public boolean canShoot(long time) {
        return decorated.canShoot(time);
    }

    public boolean isDead() {
        return decorated.isDead();
    }
}
