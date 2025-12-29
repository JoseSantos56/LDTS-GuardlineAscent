package com.guardlineascent.state;

import com.guardlineascent.controller.Battlefield.BattlefieldController;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.view.BattlefieldViewer;

public class PlayState extends State<Battlefield> {
    public PlayState(Battlefield model) {
        super(
                model,
                new BattlefieldViewer(model),
                new BattlefieldController(model)
        );
    }
}
