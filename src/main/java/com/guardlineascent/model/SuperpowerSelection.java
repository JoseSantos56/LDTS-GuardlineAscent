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

    public void selectPreviousOption (){
        if(currentOption == 0) {
            currentOption = options.size() - 1;
        }
        else currentOption--;
    }

    public void selectNextOption(){
        if(currentOption == options.size() - 1){
            currentOption = 0;
        }
        else currentOption++;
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