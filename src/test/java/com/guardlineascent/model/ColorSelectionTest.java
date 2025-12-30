package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ColorSelectionTest {

    @Test
    public void colorSelectionTest() {
        ColorSelection colorSelection = new ColorSelection("#FF0000");

        assertEquals("#FF0000", colorSelection.getCurrentColor());
        assertEquals("", colorSelection.getNewColor());
        assertFalse(colorSelection.isShowErrorMessage());

        colorSelection.setNewColor("#000000");
        assertEquals("#000000", colorSelection.getNewColor());

        colorSelection.setShowErrorMessage(true);
        assertTrue(colorSelection.isShowErrorMessage());

        colorSelection.setShowErrorMessage(false);
        assertFalse(colorSelection.isShowErrorMessage());
    }
}
