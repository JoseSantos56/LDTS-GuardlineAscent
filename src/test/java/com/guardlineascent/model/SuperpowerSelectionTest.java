package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SuperpowerSelectionTest {

    @Test
    public void superpowerSelectionInitialStateTest() {
        SuperpowerSelection selection = new SuperpowerSelection();

        assertEquals(0, selection.getCurrentOption());
        assertEquals("#000000", selection.getBackgroundColor());
        assertEquals("#FFFFFF", selection.getStringColor());
        assertEquals("#FFDD00", selection.getHighlightColor());
    }

    @Test
    public void superpowerSelectionOptionsListStateTest() {
        SuperpowerSelection selection = new SuperpowerSelection();
        List<String> expectedOptions = java.util.Arrays.asList(
                "3x speed",
                "shield",
                "deadlier gun",
                "return"
        );
        assertEquals(expectedOptions, selection.getOptions());
        assertEquals(4, selection.getOptions().size());
    }

    @Test
    public void selectNextOptionTest() {
        SuperpowerSelection selection = new SuperpowerSelection();

        selection.selectNextOption();
        assertEquals(1, selection.getCurrentOption());

        selection.selectNextOption();
        selection.selectNextOption();
        selection.selectNextOption();
        assertEquals(0, selection.getCurrentOption());
    }

    @Test
    public void selectPreviousOptionTest() {
        SuperpowerSelection selection = new SuperpowerSelection();

        selection.selectPreviousOption();
        assertEquals(3, selection.getCurrentOption());

        selection.selectPreviousOption();
        assertEquals(2, selection.getCurrentOption());
    }
}