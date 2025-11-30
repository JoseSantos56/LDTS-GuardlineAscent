import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

public abstract class GameScreen {
    public abstract void draw(TextGraphics screen);
    public abstract void processKey(KeyStroke key);
}
