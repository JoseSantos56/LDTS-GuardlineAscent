package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Settings;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.SettingsViewer;
import com.guardlineascent.view.Viewer;

public class HomeState extends State<Menu> {
    public HomeState() {
        super(new Menu());
    }

    @Override
    protected Viewer<Menu> getSubClassViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getSubClassController() {
        return new MenuController(getModel());
    }
}