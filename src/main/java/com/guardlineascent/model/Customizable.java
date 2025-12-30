package com.guardlineascent.model;

public interface Customizable {
    enum TYPE {BACKGROUND, STRING, HIGHLIGHT}

    String getBackgroundColor();
    String getStringColor();
    String getHighlightColor();

    void setBackgroundColor(String backgroundColor);
    void setStringColor(String stringColor);
    void setHighlightColor(String highlightColor);
}