package com.guardlineascent.state;

import com.guardlineascent.Game;
import com.guardlineascent.controller.BattlefieldController;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.BattlefieldViewer;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.Viewer;

public class PlayState extends State<Battlefield> {
    @Override
    protected Battlefield getSubClassModel() {
        return new Battlefield();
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