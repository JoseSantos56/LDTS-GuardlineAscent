package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;

import com.guardlineascent.model.Position;

import java.util.List;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu model) {
        super(model);
    }

    @Override
    public void drawModel(GUI gui) {
        Menu menu = getModel();

        gui.drawFill(menu.getBackgroundColor());

        gui.drawTextCentered("HOME PAGE", menu.getStringColor(), menu.getBackgroundColor(), 10);

        List<String> options = menu.getOptions();

        for (int i = 0; i < options.size(); i++) {
            int y = 15 + 3 * i;
            String fgColor = (i == menu.getCurrentOption()) ? menu.getHighlightColor() : menu.getStringColor();

            gui.drawTextCentered(options.get(i), fgColor, menu.getBackgroundColor(), y);

        }
    }
}