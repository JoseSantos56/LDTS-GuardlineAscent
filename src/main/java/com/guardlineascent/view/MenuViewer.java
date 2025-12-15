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

        gui.drawText("HOME PAGE", menu.getStringColor(), menu.getBackgroundColor(), new Position(28, 10));

        List<String> options = menu.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 15 + 3 * i;
            if(i == menu.getCurrentOption()){
                gui.drawText(options.get(i), menu.getHighlightColor(), menu.getBackgroundColor(), new Position(29, y));
            }
            else{
                gui.drawText(options.get(i), menu.getStringColor(), menu.getBackgroundColor(), new Position(29, y));
            }
        }
    }
}
