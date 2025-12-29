package com.guardlineascent.state;

import com.guardlineascent.controller.MenuController;
import com.guardlineascent.model.Menu;
import com.guardlineascent.view.MenuViewer;

public class HomeState extends State<Menu> {
    public HomeState(Menu model) {
        super(
                model,
                new MenuViewer(model),
                new MenuController(model)
        );
    }
}
