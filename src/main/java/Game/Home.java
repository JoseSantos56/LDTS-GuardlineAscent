package Game;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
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
        homeOptions.add("Game.Settings");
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

    @Override
    public void draw(TextGraphics graphics) {

        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(44,7,"HOME PAGE");

        // Set buttons
        for (int i =  0; i < homeOptions.size(); i++){
            int y = 12 + 3 * i;
            if(i == selectIndex){
                selected_button(graphics,homeOptions.get(i),45,y);
            }
            else{
                normal_button(graphics,homeOptions.get(i),45,y);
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

    public void setIndex(int newSelectIndex){       // Created for the tests
        selectIndex = newSelectIndex;
    }
}