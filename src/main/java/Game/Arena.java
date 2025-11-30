package Game;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

public class Arena extends GameScreen {
    private Player player;
    private Settings settings;

    public Arena(Settings settings) {
        player = new Player();
        this.settings = settings;
    }

    @Override
    public void processKey(KeyStroke key) {

    }

    @Override
    public void draw(TextGraphics graphics) {
        // Usa settings.getPlayerColor() somewhere
    }
}
