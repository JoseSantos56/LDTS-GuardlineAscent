package Game;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import static java.util.HexFormat.isHexDigit;

public class ColorInput extends GameScreen {
    private String backgroundColor;
    private String stringColor;
    private String newColor;
    private String currentColor;
    private int index;
    private boolean showErrorMessage;
    private String errorMessage;

    public ColorInput(String backgroundColor, String stringColor, String currentColor, int index) {
        this.backgroundColor = backgroundColor;
        this.stringColor = stringColor;
        this.currentColor = currentColor;
        this.index = index;
        newColor = "";
        showErrorMessage = false;
        errorMessage = "Please provide a valid hex code.";
    }

    @Override
    public void processKey(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (newColor.length() < 6 && isHexDigit(c)) {
                newColor = newColor.concat(String.valueOf(key.getCharacter()).toUpperCase());
                if (showErrorMessage) showErrorMessage = false;
            }
        } else if (key.getKeyType() == KeyType.Backspace) {
            if (!newColor.isEmpty()) {
                newColor = newColor.substring(0, newColor.length() - 1);
                if (showErrorMessage) showErrorMessage = false;
            }
        }
    }

    @Override
    public void draw(TextGraphics graphics) {

        // Background colour
        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.fill(' ');

        graphics.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        graphics.setForegroundColor(TextColor.Factory.fromString(stringColor));
        graphics.putString(43,4,"Color Input Page");

        graphics.putString(44,9,"Current Value:");

        if (!currentColor.isEmpty()) graphics.putString(47,12, currentColor);
        else graphics.putString(49,12,"None");

        graphics.putString(46,17,"New Value:");

        if (!newColor.isEmpty()) graphics.putString(47,20, newColor);
        else graphics.putString(49,20,"None");

        if (showErrorMessage) graphics.putString(35, 25, errorMessage);
    }

    public String getColor() {
        return newColor;
    }

    public int getIndex() {
        return index;
    }

    public void printErrorMessage() {
        showErrorMessage = true;
    }
}