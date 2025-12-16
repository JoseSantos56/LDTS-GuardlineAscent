package com.guardlineascent.model;

import com.guardlineascent.view.Viewport;

import java.util.ArrayList;
import java.util.List;

public class Battlefield implements ObservableBattlefield {
    private Viewport viewport;
    private Player player;
    private List<Wall> walls;
    private int currentLevel = 0;
    private boolean hasWon = false;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";

    private final List<LevelEventsListener> listeners = new ArrayList<>();

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setViewport(Viewport viewport) {
        this.viewport = viewport;
    }

    public void addListener(LevelEventsListener listener) {
        listeners.add(listener);
    }

    public void updatePlayer(Player player) {
        int newLevel = calculatePlayerLevel(player.getPosition().getY());
        if (newLevel != currentLevel) {
            currentLevel = newLevel;
            notifyLevelChange();
        }

        // other update logic: enemies, bullets, collisions
    }

    private int calculatePlayerLevel(int playerY) {
        if (playerY < 12) return 2;
        else if (playerY < 24) return 1;
        else return 0;
    }

    private void notifyLevelChange() {
        LevelChangeEvent event = new LevelChangeEvent(currentLevel);
        for (LevelEventsListener l : listeners) {
            l.onLevelChange(event);
        }
    }

    public boolean hasWon() {
        return hasWon;
    }

    public boolean isClear(Position position) {
        return true;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringColor() {
        return stringColor;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public Viewport getViewport() {
        return viewport;
    }
}