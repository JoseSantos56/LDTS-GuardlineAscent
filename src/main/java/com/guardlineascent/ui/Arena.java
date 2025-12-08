package com.guardlineascent.ui;
import com.googlecode.lanterna.input.KeyStroke;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;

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
    public void draw(GenericGUI gui) {
        gui.drawArena(player);
    }
}
