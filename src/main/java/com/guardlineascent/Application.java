package com.guardlineascent;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args)
            throws IOException, URISyntaxException, InterruptedException, FontFormatException {
        new Game().start();
    }
}