package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MenuTest {

    @Test
    public void menuInitialStateTest() {
        Menu menu = new Menu();

        assertEquals(0, menu.getCurrentOption());
        assertEquals("#000000", menu.getBackgroundColor());
        assertEquals("#FFFFFF", menu.getStringColor());
        assertEquals("#FFDD00", menu.getHighlightColor());

        List<String> expectedOptions = Arrays.asList(
                "start",
                "controls",
                "settings",
                "exit"
        );
        assertEquals(expectedOptions, menu.getOptions());
    }

    @Test
    public void selectNextOptionTest() {
        Menu menu = new Menu();
        int lastIndex = menu.getOptions().size() - 1;

        menu.selectNextOption();
        assertEquals(1, menu.getCurrentOption());

        menu.setCurrentOption(lastIndex);
        menu.selectNextOption();
        assertEquals(0, menu.getCurrentOption());

    }

    @Test
    public void selectPreviousOptionTest() {
        Menu menu = new Menu();
        int lastIndex = menu.getOptions().size() - 1;

        menu.selectPreviousOption();
        assertEquals(lastIndex, menu.getCurrentOption());

        menu.selectPreviousOption();
        assertEquals(2, menu.getCurrentOption());
    }

    @Test
    public void settingsSettersAndGettersTest() {
        Menu menu = new Menu();

        menu.setBackgroundColor("#123456");
        assertEquals("#123456", menu.getBackgroundColor());

        menu.setStringColor("#654321");
        assertEquals("#654321", menu.getStringColor());

        menu.setHighlightColor("#AABBCC");
        assertEquals("#AABBCC", menu.getHighlightColor());

        menu.setCurrentOption(2);
        assertEquals(2, menu.getCurrentOption());
    }
}