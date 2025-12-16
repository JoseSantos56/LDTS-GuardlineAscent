package com.guardlineascent.model;

public class WeaponBoostDecorator extends PlayerDecorator {
    public WeaponBoostDecorator(Player player) {
        super(player);
    }

    @Override
    public int getDamagePerBullet() {
        return decorated.getDamagePerBullet() * 2;
    }

    @Override
    public long getRecoilTime() {
        return decorated.getRecoilTime() / 2;
    }
}
