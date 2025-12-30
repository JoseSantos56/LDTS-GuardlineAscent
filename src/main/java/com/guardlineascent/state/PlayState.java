package com.guardlineascent.state;

import com.guardlineascent.controller.Battlefield.BattlefieldController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.BattlefieldViewer;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.Viewer;

public class PlayState extends State<Battlefield> {
    public PlayState(Battlefield model) {
        super(model);
    }

    @Override
    protected Viewer<Battlefield> createViewer() {
        return new BattlefieldViewer(getModel());
    }

    @Override
    protected Controller<Battlefield> createController() {
        return new BattlefieldController(getModel());
    }
}
