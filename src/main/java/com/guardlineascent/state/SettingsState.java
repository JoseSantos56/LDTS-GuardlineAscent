package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.SettingsController;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Settings;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.SettingsViewer;
import com.guardlineascent.view.Viewer;

public class SettingsState extends State<Settings> {
    public SettingsState(Settings model, Menu homeStateModel, Battlefield playStateModel) {
        super(
                model,
                new SettingsViewer(model),
                new SettingsController(model, homeStateModel, playStateModel)
        );
    }
}
