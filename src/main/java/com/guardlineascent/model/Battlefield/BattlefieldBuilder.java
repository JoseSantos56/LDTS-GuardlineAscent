package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Battlefield.Knight.BasicKnight;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Knight.KnightBoostDecorator;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Battlefield.Shooter.BasicShooter;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;
import com.guardlineascent.model.Battlefield.Shooter.ShooterBoostDecorator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class BattlefieldBuilder {
    private final List<String> lines;
    private int firstDelimiter;
    private int secondDelimiter;

    public BattlefieldBuilder() throws IOException {
        URL resource = BattlefieldBuilder.class.getResource("/map");
        BufferedReader br =
                Files.newBufferedReader(Paths.get(resource.getFile()), StandardCharsets.UTF_8);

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

        for (int y = 1; y < lines.size() - 1; y++) {
            String line = lines.get(y);
            for (int x = 1; x < line.length() - 1; x++)
                if (line.charAt(x) == 'O') obstacles.add(new Obstacle(x, y));
        }

        return obstacles;
    }

    private void setDelimiters() {
        for (int y = 2; y < lines.size() - 2; y++) {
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

    private List<Shooter> createShooters() {
        List<Shooter> shooters = new ArrayList<>();

        for (int y = 1; y < secondDelimiter; y++) {
            String line = lines.get(y);
            if (line.charAt(0) == 'A') shooters.add(new ShooterBoostDecorator(new ShooterBoostDecorator(new BasicShooter(0, y))));
            if (line.charAt(line.length() - 1) == 'A') shooters.add(new ShooterBoostDecorator(new ShooterBoostDecorator(new BasicShooter(line.length() - 1, y))));
        }
        for (int y = secondDelimiter + 1; y < firstDelimiter; y++) {
            String line = lines.get(y);
            if (line.charAt(0) == 'A') shooters.add(new ShooterBoostDecorator(new BasicShooter(0, y)));
            if (line.charAt(line.length() - 1) == 'A') shooters.add(new ShooterBoostDecorator(new BasicShooter(line.length() - 1, y)));
        }
        for (int y = firstDelimiter + 1; y < lines.size() - 1; y++) {
            String line = lines.get(y);
            if (line.charAt(0) == 'A') shooters.add(new BasicShooter(0, y));
            if (line.charAt(line.length() - 1) == 'A') shooters.add(new BasicShooter(line.length() - 1, y));
        }

        return shooters;
    }

    private List<Knight> createKnights() {
        List<Knight> knights = new ArrayList<>();

        for (int y = 1; y < secondDelimiter; y++) {
            String line = lines.get(y);
            for (int x = 1; x < line.length() - 1; x++)
                if (line.charAt(x) == 'C') knights.add(new KnightBoostDecorator(new KnightBoostDecorator(new BasicKnight(x, y))));
        }
        for (int y = secondDelimiter + 1; y < firstDelimiter; y++) {
            String line = lines.get(y);
            for (int x = 1; x < line.length() - 1; x++)
                if (line.charAt(x) == 'C') knights.add(new KnightBoostDecorator(new BasicKnight(x, y)));
        }
        for (int y = firstDelimiter + 1; y < lines.size() - 1; y++) {
            String line = lines.get(y);
            for (int x = 1; x < line.length() - 1; x++)
                if (line.charAt(x) == 'C') knights.add(new BasicKnight(x, y));
        }

        return knights;
    }

    private Gem createGem() {
        for (int y = 1; y < secondDelimiter; y++) {
            String line = lines.get(y);
            for (int x = 1; x < line.length() - 1; x++) {
                if (line.charAt(x) == 'G') {
                    return new Gem(x, y);
                }
            }
        }
        return null;
    }

    public Battlefield build(Player player, int screenHeight, long time) {
        Viewport viewport = new Viewport(screenHeight, lines.size());
        Battlefield battlefield = new Battlefield(player, viewport, firstDelimiter, secondDelimiter, time);
        battlefield.setShooters(createShooters());
        battlefield.setKnights(createKnights());
        battlefield.setWalls(createWalls());
        battlefield.setObstacles(createObstacles());
        battlefield.setDelimiters(createDelimiters());
        battlefield.setGem(createGem());
        return battlefield;
    }
}