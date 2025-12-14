package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.SettingsController;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Settings;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.SettingsViewer;
import com.guardlineascent.view.Viewer;

public class SettingsState extends State<Settings> {
    private Menu homeStateModel;
    private Battlefield playStateModel;
    public SettingsState(Menu homeStateModel, Battlefield playStateModel) {
        super(new Settings());
        this.homeStateModel = homeStateModel;
        this.playStateModel = playStateModel;
    }

    @Override
    protected Viewer<Settings> getSubClassViewer() {
        return new SettingsViewer(getModel());
    }

    @Override
    protected Controller<Settings> getSubClassController() {
        return new SettingsController(getModel(), homeStateModel, playStateModel);
    }
}
