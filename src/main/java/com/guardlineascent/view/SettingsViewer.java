package com.guardlineascent.view;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Settings;

import java.util.List;

public class SettingsViewer extends Viewer<Settings> {
    public SettingsViewer(Settings model) {
        super(model);
    }

    @Override
    public void drawModel(GUI gui) {
        Settings settings = getModel();

        gui.drawFill(settings.getBackgroundColor());

        gui.drawCenteredText("SETTINGS", settings.getStringColor(), settings.getBackgroundColor(), 3);

        List<String> options = settings.getOptions();
        for (int i =  0; i < options.size() - 1; i++){
            int y = 8 + 3 * i;
            String fgColor = (i == settings.getCurrentOption()) ? settings.getHighlightColor() : settings.getStringColor();

            gui.drawCenteredText(options.get(i), fgColor, settings.getBackgroundColor(), y);
        }
        if(7 == settings.getCurrentOption()){
            gui.drawCenteredText(options.get(7), settings.getHighlightColor(), settings.getBackgroundColor(), 30);
        }
        else{
            gui.drawCenteredText(options.get(7), settings.getStringColor(), settings.getBackgroundColor(), 30);
        }
    }
}