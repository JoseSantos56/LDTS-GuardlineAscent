package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SettingsTest {

    @Test
    public void settingsInitialStateTest() {
        Settings settings = new Settings();

        assertEquals(0, settings.getCurrentOption());
        assertEquals("#000000", settings.getBackgroundColor());
        assertEquals("#FFFFFF", settings.getStringColor());
        assertEquals("#FFDD00", settings.getHighlightColor());

        List<String> exceptedOptions = Arrays.asList(
                "change homepage background color",
                "change homepage string color",
                "change homepage highlight color",
                "change background color",
                "change string color",
                "change highlight color",
                "return"
        );
        assertEquals(exceptedOptions, settings.getOptions());
    }

    @Test
    public void selectNextOptionTest() {
        Settings settings = new Settings();
        int lastIndex = settings.getOptions().size() - 1;

        settings.selectNextOption();
        assertEquals(1, settings.getCurrentOption());

        settings.selectNextOption();
        assertEquals(2, settings.getCurrentOption());

        settings.setCurrentOption(lastIndex);
        settings.selectNextOption();
        assertEquals(0, settings.getCurrentOption());

    }

    @Test
    public void selectPreviousOptionTest() {
        Settings settings = new Settings();
        int lastIndex = settings.getOptions().size() - 1;

        settings.selectPreviousOption();
        assertEquals(lastIndex, settings.getCurrentOption());

        settings.selectPreviousOption();
        assertEquals(5, settings.getCurrentOption());

        settings.selectPreviousOption();
        assertEquals(4, settings.getCurrentOption());
    }

    @Test
    public void settingsSettersAndGettersTest() {
        Settings settings = new Settings();

        settings.setBackgroundColor("#123456");
        assertEquals("#123456", settings.getBackgroundColor());

        settings.setStringColor("#654321");
        assertEquals("#654321", settings.getStringColor());

        settings.setHighlightColor("#AABBCC");
        assertEquals("#AABBCC", settings.getHighlightColor());

        settings.setCurrentOption(3);
        assertEquals(3, settings.getCurrentOption());
    }
}
