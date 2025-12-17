package com.guardlineascent.model;

public class ShieldHpUpdateEvent implements GameEvent{
    private int newHp;

    public ShieldHpUpdateEvent(int newHp) {
        this.newHp = newHp;
    }

    public int getNewHp() {
        return newHp;
    }
}
