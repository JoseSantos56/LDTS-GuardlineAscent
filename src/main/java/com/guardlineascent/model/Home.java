package com.guardlineascent.model;

import com.googlecode.lanterna.input.KeyStroke;

import java.util.ArrayList;
import java.util.List;

public class Home extends GameScreen {
    private List<String> homeOptions;
    private int selectIndex;
    private String backgroundColor;
    private String stringColor;
    private String highlightColor;
    public Home(String backgroundColor, String stringColor, String highlightColor) {
        homeOptions = new ArrayList<>();
        // We can add more if we need
        homeOptions.add("Start");
        homeOptions.add("Settings");
        homeOptions.add("Exit");
        selectIndex = 0;
        this.backgroundColor = backgroundColor == null ? "#000000" : backgroundColor;
        this.stringColor = stringColor == null ? "#FFFFFF" : stringColor;
        this.highlightColor = highlightColor == null ? "#00FF00" : highlightColor;
    }

    @Override
    public void processKey(KeyStroke key) {
        switch (key.getKeyType()) {
            case ArrowUp -> this.moveUp();
            case ArrowDown -> this.moveDown();
        }
    }

    public void moveUp(){
        if(selectIndex == 0) {
            selectIndex = homeOptions.size() - 1;
        }
        else selectIndex--;
    }

    public void moveDown(){
        if(selectIndex == homeOptions.size() - 1){
            selectIndex = 0;
        }
        else selectIndex++;
    }

    public int getSelectIndex() {
        return selectIndex;
    }

    public List<String> getHomeOptions() {
        return homeOptions;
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

    public void setIndex(int newSelectIndex){       // Created for the tests
        selectIndex = newSelectIndex;
    }
}