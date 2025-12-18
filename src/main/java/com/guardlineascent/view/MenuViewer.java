package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;

import com.guardlineascent.model.Position;

import java.util.List;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Menu menu = getModel();

        gui.drawFill(menu.getBackgroundColor());

        gui.drawCenteredText("GUARDLINE ASCENT", menu.getStringColor(), menu.getBackgroundColor(), 6);

        List<String> options = menu.getOptions();

        for (int i = 0; i < options.size(); i++) {
            int y = 12 + 3 * i;
            String fgColor = (i == menu.getCurrentOption()) ? menu.getHighlightColor() : menu.getStringColor();

            gui.drawCenteredText(options.get(i), fgColor, menu.getBackgroundColor(), y);

        }

        gui.drawCenteredText("ldts 25/26 project | 15-03", "#FFFFFF", "#000000", 29);
    }
}