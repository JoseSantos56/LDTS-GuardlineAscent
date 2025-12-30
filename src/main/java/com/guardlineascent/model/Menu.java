package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class Menu implements Customizable {
    private List<String> options;
    private int currentOption;
    private String backgroundColor;
    private String stringColor;
    private String highlightColor;

    public Menu() {
        options = Arrays.asList(
                "start",
                "controls",
                "settings",
                "exit"
        );
        currentOption = 0;
        backgroundColor = "#000000";
        stringColor = "#FFFFFF";
        highlightColor = "#FFDD00";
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

    public int getCurrentOption() {
        return currentOption;
    }

    public List<String> getOptions() {
        return options;
    }

    @Override
    public String getBackgroundColor() {
        return backgroundColor;
    }

    @Override
    public String getStringColor() {
        return stringColor;
    }

    @Override
    public String getHighlightColor() {
        return highlightColor;
    }

    public void resetColors() {
        backgroundColor = "#000000";
        stringColor = "#FFFFFF";
        highlightColor = "#FFDD00";
    }

    @Override
    public void setBackgroundColor(String newBackgroundColor) {
        backgroundColor = newBackgroundColor;
    }

    @Override
    public void setStringColor(String newStringColor) {
        stringColor = newStringColor;
    }

    @Override
    public void setHighlightColor(String newHighlightColor) {
        highlightColor = newHighlightColor;
    }
}