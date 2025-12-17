package com.guardlineascent.model;

public interface ShieldUser {
    void changeShield();
    void addListener(ShieldEventsListener listener);
    void setLevel(int newLevel);
}
