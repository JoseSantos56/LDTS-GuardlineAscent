package com.guardlineascent.model;

import com.guardlineascent.view.Viewport;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class BattlefieldBuilder {
    private final List<String> lines;

    public BattlefieldBuilder() throws IOException {
        URL resource = BattlefieldBuilder.class.getResource("/map");
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));

        lines = readLines(br);
    }

    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; )
            lines.add(line);
        return lines;
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++)
                if (line.charAt(x) == '#') walls.add(new Wall(x, y));
        }

        return walls;
    }

    public Battlefield build(Player player, int screenHeight) {
        Battlefield battlefield = new Battlefield();
        Viewport viewport = new Viewport(screenHeight, lines.size());
        battlefield.setPlayer(player);
        battlefield.setWalls(createWalls());
        battlefield.setViewport(viewport);
        return battlefield;
    }
}
