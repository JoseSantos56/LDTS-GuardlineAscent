package Game;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

public class Arena extends GameScreen {
    private Player player;

    public Arena(String playerColor) {
        player = new Player(playerColor, new Position(50, 15), "o");
    }

    @Override
    public void processKey(KeyStroke key) {
        // tecla para abrir menu de pausa (que inclui o botão para sair), setas para mover jogador...
    }

    @Override
    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fill(' ');
        player.draw(graphics);
    }
}
