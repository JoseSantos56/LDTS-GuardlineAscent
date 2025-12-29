package com.guardlineascent.model.Battlefield.Player;

public class WeaponBoostDecorator extends PlayerDecorator {
    public WeaponBoostDecorator(Player player) {
        super(player);
    }

    @Override
    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet() * 2;
    }

    @Override
    public long getCooldown() {
        return decorated.getCooldown() / 2;
    }
}
