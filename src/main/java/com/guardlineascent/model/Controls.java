package com.guardlineascent.model;

import java.util.Arrays;
import java.util.List;

public class Controls {
    private List<String> controls = Arrays.asList(
        "move - arrow keys",
        "shoot - W / A / S / D",
        "activate shield - R"
    );
    private String backgroundColor = "#000000";
    private String stringColor = "#FFFFFF";

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringColor() {
        return stringColor;
    }

    public List<String> getControls() {
        return controls;
    }
}
