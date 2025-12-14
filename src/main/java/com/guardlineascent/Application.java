package com.guardlineascent;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args) {
        try {
            new Game().start();
        } catch (IOException | FontFormatException | URISyntaxException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
