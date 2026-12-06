package me.jakubok.nationsmod.geometry;

public class Vector {
    public final double v1, v2;

    public Vector(Point tail, Point head) {
        this.v1 = head.key - tail.key;
        this.v2 = head.value - tail.value;
    }

    public double crossProduct(Vector b) {
        return this.v1 * b.v2 - this.v2 * b.v1;
    }
}
