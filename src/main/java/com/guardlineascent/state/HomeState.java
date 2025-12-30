package com.guardlineascent.state;

import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.MenuViewer;
import com.guardlineascent.view.Viewer;

public class HomeState extends State<Menu> {
    public HomeState(Menu model) {
        super(model);
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> createController() {
        return new MenuController(getModel());
    }
}
