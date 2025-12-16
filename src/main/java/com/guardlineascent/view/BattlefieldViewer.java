package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Player;
import com.guardlineascent.model.Position;

public class BattlefieldViewer extends Viewer<Battlefield> {
    public BattlefieldViewer(Battlefield model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Player player = getModel().getPlayer();
        gui.drawPlayer(player.getColor(), player.getPosition());

        gui.drawText("Health: " + player.getHp(), getModel().getStringColor(), getModel().getBackgroundColor(), new Position(29, 30));
    }
}
