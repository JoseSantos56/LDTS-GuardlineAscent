package com.guardlineascent.gui;

import com.guardlineascent.model.Position;
import java.io.IOException;

public interface GUI {
    enum ACTION {ARROW_UP, ARROW_DOWN, SHOOT_UP, SHOOT_DOWN, SHOOT_LEFT, SHOOT_RIGHT, ACTIVATE, ARROW_LEFT, ARROW_RIGHT, SELECT, BACK, ESCAPE, NONE, SHUTDOWN, INVALID}

    record Input(ACTION action, Character c) {};

    ACTION getAction() throws IOException;

    Input getActionAndChar() throws IOException;

    void drawFill(String color);
    void drawText(String text, String fgColor, String bgColor, Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void drawCharacter(String color, char c, Position position);
    void drawPlayer(Position position);
    void drawWall(Position position);
    void drawObstacle(Position position);
    void drawDelimiter(Position position);
    void drawShooter(Position position, boolean dead);
    void drawKnight(Position position, boolean dead);
    void drawBullet(Position position, boolean fromEnemy);
    void drawGem(Position position);
    int getHeight();
    int getWidth();
    void drawTextCentered(String text, String fgColor, String bgColor, int y);
}