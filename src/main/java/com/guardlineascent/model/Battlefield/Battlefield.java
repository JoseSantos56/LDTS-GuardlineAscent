package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Position;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Battlefield.Player.ShieldEventsListener;
import com.guardlineascent.model.Battlefield.Player.ShieldHpUpdateEvent;
import com.guardlineascent.model.Battlefield.Player.ShieldUser;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;

import java.util.ArrayList;
import java.util.List;

public class Battlefield implements ShieldEventsListener {
    private Viewport viewport;
    private Player player;
    private List<Wall> walls;
    private List<Obstacle> obstacles;
    private List<Delimiter> delimiters;
    private List<Shooter> shooters;
    private List<Knight> knights;
    private List<Bullet> bullets = new ArrayList<>();
    private Gem gem;
    private long initialBattlefieldTime;
    private long totalPauseTime = 0;
    private boolean hasShield = false;
    private int shieldHp = 1500;
    private int firstDelimiter;
    private int secondDelimiter;
    private int currentLevel = 0;
    private boolean hasWon = false;
    private String backgroundColor = "#424242";
    private String stringColor = "#FFFFFF";

    public Battlefield(Player player, Viewport viewport, int firstDelimiter, int secondDelimiter, long initialTime) {
        this.player = player;
        this.viewport = viewport;
        this.firstDelimiter = firstDelimiter;
        this.secondDelimiter = secondDelimiter;
        initialBattlefieldTime = initialTime;

        if (player instanceof ShieldUser user) {
            user.addListener(this);
            hasShield = true;
        }
    }

    public boolean hasShield() {
        return hasShield;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public List<Delimiter> getDelimiters() {
        return delimiters;
    }

    public List<Shooter> getShooters() {
        return shooters;
    }

    public List<Knight> getKnights() {
        return knights;
    }

    public Gem getGem() {
        return gem;
    }

    public void addPauseTime(long time) {
        this.totalPauseTime += time;
    }

    public long getTotalPauseTime() {
        return totalPauseTime;
    }

    public long getInitialBattlefieldTime() {
        return initialBattlefieldTime;
    }

    public void setShooters(List<Shooter> shooters) {
        this.shooters = shooters;
    }

    public void setKnights(List<Knight> knights) {
        this.knights = knights;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
    }

    public void setDelimiters(List<Delimiter> delimiters) {
        this.delimiters = delimiters;
    }

    public void setGem(Gem gem) {
        this.gem = gem;
    }

    public void update() {
        int newLevel = calculatePlayerLevel(player.getPosition().getY());
        if (newLevel != currentLevel) {
            currentLevel = newLevel;
            notifyLevelChange();
        }
    }

    private int calculatePlayerLevel(int playerY) {
        if (playerY < secondDelimiter) return 2;
        else if (playerY < firstDelimiter) return 1;
        else return 0;
    }

    private void notifyLevelChange() {
        if (player instanceof ShieldUser user) {
            user.setLevel(currentLevel);
        }
    }

    public boolean hasWon() {
        return hasWon;
    }

    public void won() {
        hasWon = true;
    }

    public boolean isClearForPlayer(Position position) {
        for (Wall w : walls) {
            if (w.getPosition().equals(position)) return false;
        }
        for (Obstacle o : obstacles) {
            if (o.getPosition().equals(position)) return false;
        }
        for (Shooter s : shooters) {
            if (s.getPosition().equals(position)) return false;
        }
        for (Knight k : knights) {
            if (k.getPosition().equals(position)) return false;
        }
        return true;
    }

    public boolean isClearForKnight(Position position) {
        for (Obstacle o : obstacles) {
            if (o.getPosition().equals(position)) return false;
        }
        for (Knight k : knights) {
            if (k.getPosition().equals(position)) return false;
        }
        if (player.getPosition().equals(position)) return false;
        if (gem.getPosition().equals(position)) return false;
        return true;
    }

    @Override
    public void onShieldHpUpdate(ShieldHpUpdateEvent event) {
        shieldHp = event.getNewHp();
    }

    public int getShieldHp() {
        return shieldHp;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getStringColor() {
        return stringColor;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public Viewport getViewport() {
        return viewport;
    }

    public void addBullet(Bullet bullet) {
        bullets.add(bullet);
    }

    public void removeBullet(Bullet bullet) {
        bullets.remove(bullet);
    }

    public List<Bullet> getBullets() {
        return bullets;
    }
}
