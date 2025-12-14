package com.guardlineascent.state;

import com.guardlineascent.controller.BattlefieldController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.view.BattlefieldViewer;
import com.guardlineascent.view.Viewer;

public class PlayState extends State<Battlefield> {
    public PlayState() {
        super(new Battlefield());
    }

    @Override
    protected Viewer<Battlefield> getSubClassViewer() {
        return new BattlefieldViewer(getModel());
    }

    @Override
    protected Controller<Battlefield> getSubClassController() {
        return new BattlefieldController(getModel());
    }
}