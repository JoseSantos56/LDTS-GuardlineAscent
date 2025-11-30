package Game;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.util.ArrayList;
import java.util.List;

public class Settings extends GameScreen {
    private List<String> homeOptions;
    private int selectIndex;
    private String playerColor;
    private String homepageBackgroundColor;
    private String homepageStringColor;
    private String homepageHighlightColor;
    private String backgroundColor;
    private String stringColor;
    private String highlightColor;

    public Settings() {
        homeOptions = new ArrayList<>();
        homeOptions.add("Change Game.Player Color");
        homeOptions.add("Change Homepage Background Color");
        homeOptions.add("Change Homepage String Color");
        homeOptions.add("Change Homepage Highlight Color");
        homeOptions.add("Change Background Color");
        homeOptions.add("Change String Color");
        homeOptions.add("Change Highlight Color");
        homeOptions.add("Return"); // Tem de estar na última posição da lista para funcionar corretamente
        selectIndex = 0;
        playerColor = "#FF0000";
        homepageBackgroundColor = "#000000";
        homepageStringColor = "#FFFFFF";
        homepageHighlightColor = "#00FF00";
        backgroundColor = "#444444";
        stringColor = "#AAAAAA";
        highlightColor = "#0000FF";
    }

    public List<String> getHomeOptions() {
        return homeOptions;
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

    @Override
    public void draw(TextGraphics graphics) {

        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(43,2,"Game.Settings Page");

        // Set buttons
        for (int i =  0; i < homeOptions.size(); i++){
            int y = 6 + 3 * i;
            if(i == selectIndex){
                selected_button(graphics,homeOptions.get(i),40,y);
            }
            else{
                normal_button(graphics,homeOptions.get(i),40,y);
            }
        }
    }

    private void selected_button(TextGraphics graphics,String s, int x, int y){
        graphics.setBackgroundColor(TextColor.Factory.fromString(highlightColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.putString(x,y,s);
    }

    private void normal_button(TextGraphics graphics,String s, int x, int y){
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(x,y,s);
    }

    public void resetSelectIndex() {
        selectIndex = 0;
    }
}