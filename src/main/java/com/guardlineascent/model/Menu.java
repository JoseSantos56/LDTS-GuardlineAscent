package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class Menu {
    private List<String> options;
    private int currentOption = 0;
    private String backgroundColor;
    private String stringColor;
    private String highlightColor;

    public Menu(String backgroundColor, String stringColor, String highlightColor) {
        options = Arrays.asList("Start", "Settings", "Exit");
        this.backgroundColor = backgroundColor == null ? "#000000" : backgroundColor;
        this.stringColor = stringColor == null ? "#FFFFFF" : stringColor;
        this.highlightColor = highlightColor == null ? "#00FF00" : highlightColor;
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

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringColor() {
        return stringColor;
    }

    public String getHighlightColor() {
        return highlightColor;
    }

    public void setCurrentOption(int newOption){       // Created for the tests
        currentOption = newOption;
    }
}