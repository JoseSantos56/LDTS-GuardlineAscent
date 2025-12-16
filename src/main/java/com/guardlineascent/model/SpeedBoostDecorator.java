package com.guardlineascent.model;

public class SpeedBoostDecorator extends PlayerDecorator {
    public SpeedBoostDecorator(Player player) {
        super(player);
    }

    @Override
    public int getSpeed() {
        return decorated.getSpeed() * 2;
    }
}