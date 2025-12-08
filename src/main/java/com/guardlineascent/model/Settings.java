package com.guardlineascent.model;

import com.googlecode.lanterna.input.KeyStroke;

import java.util.ArrayList;
import java.util.List;

public class Settings extends GameScreen {
    private List<String> settingsOptions;
    private int selectIndex;
    private String playerColor;
    private String homepageBackgroundColor;
    private String homepageStringColor;
    private String homepageHighlightColor;
    private String backgroundColor;
    private String stringColor;
    private String highlightColor;

    public Settings() {
        settingsOptions = new ArrayList<>();
        settingsOptions.add("Change Game Player Color");
        settingsOptions.add("Change Homepage Background Color");
        settingsOptions.add("Change Homepage String Color");
        settingsOptions.add("Change Homepage Highlight Color");
        settingsOptions.add("Change Background Color");
        settingsOptions.add("Change String Color");
        settingsOptions.add("Change Highlight Color");
        settingsOptions.add("Return"); // Tem de estar na última posição da lista para funcionar corretamente
        selectIndex = 0;
        playerColor = "#FF0000";
        homepageBackgroundColor = "#000000";
        homepageStringColor = "#FFFFFF";
        homepageHighlightColor = "#00FF00";
        backgroundColor = "#444444";
        stringColor = "#AAAAAA";
        highlightColor = "#0000FF";
    }

    public List<String> getSettingsOptions() {
        return settingsOptions;
    }

    public void moveUp(){
        if(selectIndex == 0) {
            selectIndex = settingsOptions.size() - 1;
        }
        else selectIndex--;
    }

    public void moveDown(){
        if(selectIndex == settingsOptions.size() - 1){
            selectIndex = 0;
        }
        else selectIndex++;
    }

    public int getSelectIndex() {
        return selectIndex;
    }

    public void setPlayerColor(String color) {
        playerColor = color;
    }

    public String getPlayerColor() {
        return playerColor;
    }

    public void setHomepageBackgroundColor(String color) {
        homepageBackgroundColor = color;
    }

    public String getHomepageBackgroundColor() {
        return homepageBackgroundColor;
    }

    public void setHomepageStringColor(String color) {
        homepageStringColor = color;
    }

    public String getHomepageStringColor() {
        return homepageStringColor;
    }

    public void setHomepageHighlightColor(String color) {
        homepageHighlightColor = color;
    }

    public String getHomepageHighlightColor() {
        return homepageHighlightColor;
    }

    public void setBackgroundColor(String color) {
        backgroundColor = color;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setStringColor(String color) {
        stringColor = color;
    }

    public String getStringColor() {
        return stringColor;
    }

    public void setHighlightColor(String color) {
        highlightColor = color;
    }

    public String getHighlightColor() {
        return highlightColor;
    }

    @Override
    public void processKey(KeyStroke key) {
        switch (key.getKeyType()) {
            case ArrowUp -> this.moveUp();
            case ArrowDown -> this.moveDown();
        }
    }

    public void resetSelectIndex() {
        selectIndex = 0;
    }
}