package com.guardlineascent.state;

import com.guardlineascent.controller.BattlefieldController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.view.BattlefieldViewer;
import com.guardlineascent.view.Viewer;

public class PlayState extends State<Battlefield> {
    public PlayState(Battlefield model) {
        super(
                model,
                new BattlefieldViewer(model),
                new BattlefieldController(model)
        );
    }
}