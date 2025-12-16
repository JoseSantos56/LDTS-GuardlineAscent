package com.guardlineascent.model;

public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Position getLeft(int speed) {
        return new Position(x - speed, y);
    }

    public Position getRight(int speed) {
        return new Position(x + speed, y);
    }

    public Position getUp(int speed) {
        return new Position(x, y - speed);
    }

    public Position getDown(int speed) {
        return new Position(x, y + speed);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }
}
