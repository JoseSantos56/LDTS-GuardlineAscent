package com.guardlineascent.view;

import com.googlecode.lanterna.TextColor;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Menu;

import com.guardlineascent.Position;

import java.util.List;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        gui.drawFill(getModel().getBackgroundColor());

        gui.drawText("HOME PAGE", getModel().getStringColor(), new Position(28, 10));

        Menu menu = getModel();
        List<String> options = menu.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 15 + 3 * i;
            if(i == menu.getCurrentOption()){
                gui.drawButton(options.get(i), menu.getHighlightColor(), menu.getBackgroundColor(), new Position(29, y));
            }
            else{
                gui.drawButton(options.get(i), menu.getBackgroundColor(), menu.getStringColor(), new Position(29, y));
            }
        }
    }
}
