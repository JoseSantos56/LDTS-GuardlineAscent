package com.guardlineascent.model;

public interface Customizable {
    enum TYPE {BACKGROUND, STRING, HIGHLIGHT}

    void setBackgroundColor(String backgroundColor);
    void setStringColor(String stringColor);
    void setHighlightColor(String highlightColor);
}