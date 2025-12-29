package com.guardlineascent.model.Battlefield.Player;

public class SpeedBoostDecorator extends PlayerDecorator {
    public SpeedBoostDecorator(Player player) {
        super(player);
    }

    @Override
    public int getSpeed() {
        return decorated.getSpeed() / 4;
    }
}