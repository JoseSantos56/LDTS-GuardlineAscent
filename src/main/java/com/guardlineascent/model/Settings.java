package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class Settings implements Customizable {
    private List<String> options;
    private int currentOption = 0;
    private Menu homeStateModel;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";
    private String highlightColor = "#FFDD00";

    public Settings(Menu model) {
        options = Arrays.asList(
                "change homepage background color",
                "change homepage string color",
                "change homepage highlight color",
                "change background color",
                "change string color",
                "change highlight color",
                "reset all",
                "return"
        );
        homeStateModel = model;
    }

    public Menu getHomeStateModel() {
        return homeStateModel;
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

    public void resetColors() {
        backgroundColor = "#000000";
        stringColor = "#FFFFFF";
        highlightColor = "#FFDD00";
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

    public void setCurrentOption(int newOption) {
        currentOption = newOption;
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