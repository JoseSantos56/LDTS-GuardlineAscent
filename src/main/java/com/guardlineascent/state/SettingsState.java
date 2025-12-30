package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.SettingsController;
import com.guardlineascent.model.Settings;
import com.guardlineascent.view.SettingsViewer;
import com.guardlineascent.view.Viewer;

public class SettingsState extends State<Settings> {
    public SettingsState(Settings model) {
        super(model);
    }

    @Override
    protected Viewer<Settings> createViewer() {
        return new SettingsViewer(getModel());
    }

    @Override
    protected Controller<Settings> createController() {
        return new SettingsController(getModel());
    }
}
