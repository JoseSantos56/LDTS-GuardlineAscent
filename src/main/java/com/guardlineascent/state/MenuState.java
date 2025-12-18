package com.guardlineascent.state;

import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.MenuViewer;

public class MenuState extends State<Menu> {
    public MenuState(Menu model) {
        super(model, new MenuViewer(model), new MenuController(model));

    }
}
