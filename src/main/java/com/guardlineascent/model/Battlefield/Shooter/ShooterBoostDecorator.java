package com.guardlineascent.model.Battlefield.Shooter;

public class ShooterBoostDecorator extends ShooterDecorator{
    public ShooterBoostDecorator(Shooter shooter) {
        super(shooter);
    }

    @Override
    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet() * 2;
    }

    @Override
    public int getCooldown() {
        return decorated.getCooldown() / 2;
    }
}
