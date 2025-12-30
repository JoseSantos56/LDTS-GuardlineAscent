package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.controller.*;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.GameOver;
import com.guardlineascent.model.Pause;
import com.guardlineascent.state.GameOverState;
import com.guardlineascent.state.PauseState;

import static com.guardlineascent.gui.GUI.ACTION.ESCAPE;
import static com.guardlineascent.gui.GUI.ACTION.SHUTDOWN;

public class BattlefieldController extends Controller<Battlefield> {
    private final PlayerController playerController;
    private final ShooterController shooterController;
    private final KnightController knightController;
    private final BulletController bulletController;

    public BattlefieldController(Battlefield model) {
        super(model);

        playerController = new PlayerController(model);
        bulletController = new BulletController(model);
        shooterController = new ShooterController(model);
        knightController = new KnightController(model);
    }

    @Override
    public void step(Game game, GUI.ACTION action, Character c, long time, int height) {
        if (action == SHUTDOWN) game.setState(null);
        else if (getModel().getPlayer().isDead() || getModel().hasWon())
            game.setState(new GameOverState(new GameOver(
                    getModel().getPlayer().getHp(),
                    time - getModel().getInitialBattlefieldTime() - getModel().getTotalPauseTime()
            )));
        else if (action == ESCAPE) game.setState(new PauseState(new Pause(getModel(), time)));
        else {
            playerController.step(game, action, c, time, height);
            shooterController.step(game, action, c, time, height);
            knightController.step(game, action, c, time, height);
            bulletController.step(game, action, c, time, height);
        }
    }
}
