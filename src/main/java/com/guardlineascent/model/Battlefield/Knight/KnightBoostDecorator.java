package com.guardlineascent.model.Battlefield.Knight;

public class KnightBoostDecorator extends KnightDecorator {
    public KnightBoostDecorator(Knight knight) {
        super(knight);
    }

    @Override
    public int getDamagePerHit() {
        return decorated.getDamagePerHit() * 2;
    }

    @Override
    public long getCooldown() {
        return decorated.getCooldown() / 2;
    }

    @Override
    public int getSpeed() {
        return decorated.getSpeed() / 2;
    }
}