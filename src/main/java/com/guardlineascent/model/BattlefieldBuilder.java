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
    private int firstDelimiter;
    private int secondDelimiter;

    public BattlefieldBuilder() throws IOException {
        URL resource = BattlefieldBuilder.class.getResource("/map");
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));

        lines = readLines(br);
        setDelimiters();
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
                if (line.charAt(x) == 'W') walls.add(new Wall(x, y));
        }

        return walls;
    }

    private List<Obstacle> createObstacles() {
        List<Obstacle> obstacles = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++)
                if (line.charAt(x) == 'O') obstacles.add(new Obstacle(x, y));
        }

        return obstacles;
    }

    private void setDelimiters() {
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            if (line.charAt(1) == 'S') {
                secondDelimiter = y;
            } else if (line.charAt(1) == 'F') {
                firstDelimiter = y;
                break;
            }
        }
    }

    private List<Delimiter> createDelimiters() {
        List<Delimiter> delimiters = new ArrayList<>();

        String line = lines.get(0);

        for (int x = 1; x < line.length() - 1; x++) delimiters.add(new Delimiter(x,firstDelimiter));

        for (int x = 1; x < line.length() - 1; x++) delimiters.add(new Delimiter(x,secondDelimiter));

        return delimiters;
    }

    public Battlefield build(Player player, int screenHeight) {
        Viewport viewport = new Viewport(screenHeight, lines.size());
        Battlefield battlefield = new Battlefield(player, viewport, firstDelimiter, secondDelimiter);
        battlefield.setWalls(createWalls());
        battlefield.setObstacles(createObstacles());
        battlefield.setDelimiters(createDelimiters());
        return battlefield;
    }
}