package com.guardlineascent.ui;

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
    public void draw(GenericGUI gui) {
        gui.drawColorInput(showErrorMessage, errorMessage, backgroundColor, stringColor, newColor, currentColor);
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