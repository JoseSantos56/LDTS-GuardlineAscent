package com.guardlineascent.state;

import com.guardlineascent.controller.SettingsController;
import com.guardlineascent.model.Settings;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.SettingsViewer;

public class SettingsState extends State<Settings> {
    public SettingsState(Settings model, Menu homeStateModel) {
        super(
                model,
                new SettingsViewer(model),
                new SettingsController(model, homeStateModel)
        );
    }
}
