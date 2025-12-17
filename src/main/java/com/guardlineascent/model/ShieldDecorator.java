package com.guardlineascent.model;

import java.util.ArrayList;
import java.util.List;

public class ShieldDecorator extends PlayerDecorator implements ShieldUser, ObservableShieldDecorator {
    private int shieldHp = 1111;
    private boolean isActivated = false;
    private int level = 0;

    private final List<ShieldEventsListener> listeners = new ArrayList<>();

    public void addListener(ShieldEventsListener listener) {
        listeners.add(listener);
    }

    public ShieldDecorator(Player player) {
        super(player);
    }

//    private void notifyShieldBreak() {
//        ShieldBreakEvent event = new ShieldBreakEvent();
//        for (ShieldEventsListener l : listeners) {
//            l.onShieldBreak(event);
//        }
//    }

    private void notifyShieldHpUpdate() {
        ShieldHpUpdateEvent event = new ShieldHpUpdateEvent(shieldHp);
        for (ShieldEventsListener l : listeners) {
            l.onShieldHpUpdate(event);
        }
    }

    public void changeShield() {
        if (shieldHp > 0) {
            isActivated = !isActivated;
        }
    }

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
//                notifyShieldBreak();
            }
        } else {
            decorated.takeDamage(amount);
        }
    }
}
