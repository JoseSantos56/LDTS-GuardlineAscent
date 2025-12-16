package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class SuperpowerSelection {
    private List<String> options;
    private int currentOption = 0;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";
    private String highlightColor = "#FFDD00";

    public SuperpowerSelection() {
        options = Arrays.asList(
                "2x Speed",
                "Shield",
                "Deadlier Gun",
                "Return"
        );
    }

    public int getCurrentOption() {
        return currentOption;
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

    public List<String> getOptions() {
        return options;
    }
}
