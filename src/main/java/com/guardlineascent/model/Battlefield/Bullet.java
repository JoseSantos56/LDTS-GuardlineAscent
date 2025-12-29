package com.guardlineascent.model.Battlefield;


import com.guardlineascent.model.Position;

public class Bullet extends Element {

    private final Direction direction;
    private int damage;
    private boolean fromEnemy;

    public Bullet(Position position, Direction direction, int damage, boolean fromEnemy) {
        super(position.getX(), position.getY());
        this.direction = direction;
        this.damage = damage;
        this.fromEnemy = fromEnemy;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getDamage() {
        return damage;
    }

    public boolean isFromEnemy() {
        return fromEnemy;
    }
}
