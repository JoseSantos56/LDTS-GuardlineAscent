package com.guardlineascent.model;

import com.guardlineascent.state.HomeState;
import com.guardlineascent.state.SettingsState;

import java.util.Arrays;
import java.util.List;

public class Settings {
    private List<String> options;
    private int currentOption = 0;
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";
    private String highlightColor = "#FFDD00";

    public Settings() {
        options = Arrays.asList(
                "Change Homepage Background Color",
                "Change Homepage String Color",
                "Change Homepage Highlight Color",
                "Change Game Player Color",
                "Change Background Color",
                "Change String Color",
                "Change Highlight Color",
                "Return"
        );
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

    public void setBackgroundColor(String newBackgroundColor) {
        backgroundColor = newBackgroundColor;
    }

    public void setStringColor(String newStringColor) {
        stringColor = newStringColor;
    }

    public void setHighlightColor(String newHighlightColor) {
        highlightColor = newHighlightColor;
    }
}