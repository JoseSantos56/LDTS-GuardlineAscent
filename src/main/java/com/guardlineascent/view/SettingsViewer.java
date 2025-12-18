package com.guardlineascent.view;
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

        gui.drawTextCentered("SETTINGS PAGE", settings.getStringColor(), settings.getBackgroundColor(), 3);

        List<String> options = settings.getOptions();
        for (int i =  0; i < options.size(); i++){
            int y = 7 + 3 * i;
            String fgColor = (i == settings.getCurrentOption()) ? settings.getHighlightColor() : settings.getStringColor();

            gui.drawTextCentered(options.get(i), fgColor, settings.getBackgroundColor(), y);
        }
    }
}