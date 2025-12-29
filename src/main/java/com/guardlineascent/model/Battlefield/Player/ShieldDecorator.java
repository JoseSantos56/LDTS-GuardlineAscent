package com.guardlineascent.model.Battlefield.Player;

import java.util.ArrayList;
import java.util.List;

public class ShieldDecorator extends PlayerDecorator implements ShieldUser {
    private int shieldHp = 3200;
    private boolean isActivated = false;
    private int level = 0;

    private final List<ShieldEventsListener> listeners = new ArrayList<>();

    @Override
    public void addListener(ShieldEventsListener listener) {
        listeners.add(listener);
    }

    public ShieldDecorator(Player player) {
        super(player);
    }

    private void notifyShieldHpUpdate() {
        ShieldHpUpdateEvent event = new ShieldHpUpdateEvent(shieldHp);
        for (ShieldEventsListener l : listeners) {
            l.onShieldHpUpdate(event);
        }
    }

    @Override
    public void changeShield() {
        if (shieldHp > 0) {
            isActivated = !isActivated;
        }
    }

    @Override
    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public void takeDamage(int amount) {
        if (isActivated) {
            int initialHp = shieldHp;
            int reducedAmount = amount - level * 12;
            shieldHp = Math.max(0, initialHp - reducedAmount);
            notifyShieldHpUpdate();
            if (shieldHp == 0) {
                decorated.takeDamage(amount-initialHp);
                isActivated = false;
            }
        } else {
            decorated.takeDamage(amount);
        }
    }
}