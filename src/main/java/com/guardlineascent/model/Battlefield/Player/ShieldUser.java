package com.guardlineascent.model.Battlefield.Player;

public interface ShieldUser {
    void changeShield();
    void addListener(ShieldEventsListener listener);
    void setLevel(int newLevel);
}
