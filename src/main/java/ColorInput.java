import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import static java.util.HexFormat.isHexDigit;

public class ColorInput extends GameScreen {
    private String backgroundColor;
    private String stringColor;
    private String color;
    private int index;

    public ColorInput(String backgroundColor, String stringColor, int index) {
        this.backgroundColor = backgroundColor;
        this.stringColor = stringColor;
        this.index = index;
        color = null;
    }

    @Override
    public void processKey(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (isHexDigit(c)) {
                if (color != null) color = color.concat(String.valueOf(key.getCharacter()));
                else color = String.valueOf(key.getCharacter());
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
        graphics.putString(43,7,"Color Input Page");

        graphics.putString(44,13,"Current Value:");

        if (color != null) graphics.putString(45,16, color);
        else graphics.putString(48,16,"None");
    }

    public String getColor() {
        return color;
    }

    public int getIndex() {
        return index;
    }

    public void printErrorMessage() {
        // TODO
    }
}
