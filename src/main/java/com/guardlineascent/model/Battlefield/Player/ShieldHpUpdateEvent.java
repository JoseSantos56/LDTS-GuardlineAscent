package com.guardlineascent.model.Battlefield.Player;

public class ShieldHpUpdateEvent {
    private int newHp;

    public ShieldHpUpdateEvent(int newHp) {
        this.newHp = newHp;
    }

    public int getNewHp() {
        return newHp;
    }
}
