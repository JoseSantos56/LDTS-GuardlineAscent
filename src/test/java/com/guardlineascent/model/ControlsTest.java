package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ControlsTest {

    @Test
    public void testConstructor() {
        Controls controls = new Controls();

        assertEquals("#000000", controls.getBackgroundColor());
        assertEquals("#FFFFFF", controls.getStringColor());

        List<String> exceptedControls = Arrays.asList(
                "move - arrow keys",
                "shoot - W / A / S / D",
                "activate shield - R"
        );

        assertEquals(exceptedControls, controls.getControls());
        assertEquals(3, controls.getControls().size());
    }
}
