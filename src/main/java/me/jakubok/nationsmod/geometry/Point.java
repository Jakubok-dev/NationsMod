package me.jakubok.nationsmod.geometry;

import me.jakubok.nationsmod.collection.Pair;
import me.jakubok.nationsmod.collection.Serialisable;
import net.minecraft.nbt.NbtCompound;

public class Point extends Pair<Integer, Integer> implements Serialisable {

    public Point(int x, int z) {
        super(x, z);
    }

    @Override
    public void readFromNbt(NbtCompound tag) {
        this.key = tag.getInt("x");
        this.value = tag.getInt("z");
    }

    public NbtCompound writeToNbtAndReturn(NbtCompound tag) {
        tag.putInt("x", this.key);
        tag.putInt("z", this.value);
        return tag;
    }

    @Override
    public void writeToNbt(NbtCompound tag) {
        this.writeToNbtAndReturn(tag);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Point))
            return false;
        Point p = (Point) obj;
        return p.key.equals(this.key) && p.value.equals(this.value);
    }

    public static double getCrossProduct(Point p1, Point p2, Point p3) {
        Vector a = new Vector(p1, p3);
        Vector b = new Vector(p1, p2);
        return a.crossProduct(b);
    }

    public static boolean areCollinear(Point p1, Point p2, Point p3) {
        return Point.getCrossProduct(p1, p2, p3) == 0d;
    }


    /**
     * @param p1 A point of the vector's tail
     * @param p2 A checked point
     * @param p3 A point of the vector's head
     * @return Whether p2 is to the left of the vector v = [p3.x - p1.x; p3.z - p1.z]
     */
    public static boolean isToTheLeft(Point p1, Point p2, Point p3) {
        return Point.getCrossProduct(p1, p2, p3) > 0d;
    }

    /**
     * @param p1 A point of the vector's tail
     * @param p2 A checked point
     * @param p3 A point of the vector's head
     * @return Whether p2 is to the right of the vector v = [p3.x - p1.x; p3.z - p1.z]
     */
    public static boolean isToTheRight(Point p1, Point p2, Point p3) {
        return Point.getCrossProduct(p1, p2, p3) < 0d;
    }
}
