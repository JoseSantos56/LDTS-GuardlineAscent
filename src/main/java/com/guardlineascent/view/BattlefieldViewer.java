package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;
import com.guardlineascent.model.Wall;

public class BattlefieldViewer extends Viewer<Battlefield> {
    public BattlefieldViewer(Battlefield model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Battlefield model = getModel();
        Player player = model.getPlayer();
        gui.drawPlayer(player.getColor(), player.getPosition());

        for (Wall w : model.getWalls()) {
            gui.drawWall(w.getPosition());
        }

        gui.drawText("Health: " + player.getHp(), model.getStringColor(), model.getBackgroundColor(), new Position(29, 32));
        gui.drawText("Level: " + model.getCurrentLevel(), model.getStringColor(), model.getBackgroundColor(), new Position(29, 30));
    }
}
