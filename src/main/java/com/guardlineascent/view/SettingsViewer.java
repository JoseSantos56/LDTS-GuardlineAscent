package com.guardlineascent.view;

import com.guardlineascent.model.Position;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Settings;

import java.util.List;

public class SettingsViewer extends Viewer<Settings> {
    public SettingsViewer(Settings model) {
        super(model);
    }

    public void drawModel(GUI gui) {
        Settings settings = getModel();

        gui.drawFill(settings.getBackgroundColor());

        gui.drawText("SETTINGS PAGE", settings.getStringColor(), settings.getBackgroundColor(), new Position(27, 3));

        List<String> options = settings.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 7 + 3 * i;
            if(i == settings.getCurrentOption()){
                gui.drawText(options.get(i), settings.getHighlightColor(), settings.getBackgroundColor(), new Position(24, y));
            }
            else{
                gui.drawText(options.get(i), settings.getStringColor(), settings.getBackgroundColor(), new Position(24, y));
            }
        }
    }
}
