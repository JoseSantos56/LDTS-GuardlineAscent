package com.guardlineascent.model;

public class LevelChangeEvent implements GameEvent {
    private int newLevel;

    public LevelChangeEvent(int newLevel) {
        this.newLevel = newLevel;
    }

    public int getNewLevel() {
        return newLevel;
    }
}
