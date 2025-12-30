package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ColorSelectionTest {

    @Test
    public void colorSelectionTest() {
        Customizable mock = mock(Customizable.class);
        when(mock.getBackgroundColor()).thenReturn("#FF0000");

        ColorSelection colorSelection = new ColorSelection(mock, Customizable.TYPE.BACKGROUND);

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
