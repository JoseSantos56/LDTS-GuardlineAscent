package com.guardlineascent.state;

import com.guardlineascent.controller.GameOverController;
import com.guardlineascent.model.GameOver;
import com.guardlineascent.view.GameOverViewer;

public class GameOverState extends State<GameOver> {
    public GameOverState(GameOver model) {
        super(
                model,
                new GameOverViewer(model),
                new GameOverController(model)
        );
    }
}