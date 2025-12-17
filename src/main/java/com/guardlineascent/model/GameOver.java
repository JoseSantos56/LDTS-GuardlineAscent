package com.guardlineascent.model;

public class GameOver {
    private int finalHp;
    private long totalTime;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";
    private String highlightColor = "#FFDD00";

    public GameOver(int finalHp, long totalTime) {
        this.finalHp = finalHp;
        this.totalTime = totalTime;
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

    public long getTotalTime() {
        return totalTime;
    }
}