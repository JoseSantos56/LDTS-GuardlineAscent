package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Position;

public class Viewport {
    private int offset = 0;
    private int screenHeight;
    private int mapHeight;

    public Viewport(int screenHeight, int mapHeight) {
        this.screenHeight = screenHeight;
        this.mapHeight = mapHeight;
    }

    public void incrementOffset() {
        offset++;
    }

    public void decrementOffset() {
        offset--;
    }

    public boolean isVisible(Position worldPos) {
        int lowerBound = mapHeight - offset - screenHeight;
        int upperBound = mapHeight - offset;
        return worldPos.getY() >= lowerBound && worldPos.getY() <= upperBound;
    }

    public Position worldToScreen(Position worldPos) {
        int lowerBound = mapHeight - offset - screenHeight;
        return new Position(worldPos.getX(), worldPos.getY() - lowerBound);
    }

    public int getMapHeight() {
        return mapHeight;
    }

    public int getScreenHeight() {
        return screenHeight;
    }

    public int getOffset() {
        return offset;
    }
}