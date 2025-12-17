package com.guardlineascent.model;

public class GameOver {
    private int finalHp;
    private boolean gotGem;
    // private long totalTime;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";
    private String highlightColor = "#FFDD00";

    public GameOver(int finalHp) {
        this.finalHp = finalHp;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringColor() {
        return stringColor;
    }

    public String getHighlightColor() {
        return highlightColor;
    }

    public int getFinalHp() {
        return finalHp;
    }
}
