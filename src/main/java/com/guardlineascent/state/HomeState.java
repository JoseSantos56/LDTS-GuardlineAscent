package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.Viewer;

public class HomeState extends State<Menu> {
    @Override
    protected Menu getSubClassModel() {
        return new Menu(null, null, null);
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