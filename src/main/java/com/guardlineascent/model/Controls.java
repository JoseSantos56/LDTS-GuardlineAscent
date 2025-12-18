package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class Controls {
    private final List<String> instructions;

    public Controls() {
        this.instructions = Arrays.asList(
                "MOVE - ARROW KEYS",
                "SHOOT - W A S D",
                "ACTIVATE - R",
                "BACK TO MENU - ESCAPE"
        );
    }
    public List<String> getInstructions() {
        return instructions;
    }
}
