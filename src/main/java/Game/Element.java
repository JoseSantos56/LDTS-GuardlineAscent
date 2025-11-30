package Game;
import com.googlecode.lanterna.graphics.TextGraphics;

public abstract class Element {
    protected String color;
    protected Position position;
    protected String figure;

    public Element(String color, Position position, String figure) {
        this.color = color;
        this.position = position;
        this.figure = figure;
    }

    public abstract void draw(TextGraphics graphics);
}