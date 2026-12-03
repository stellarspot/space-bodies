package space.math;

public class VectorMath {

    public static double sqr(Vector2D vector) {
        return sqr(vector.x()) + sqr(vector.y());
    }

    public static double length(Vector2D vector) {
        return Math.sqrt(sqr(vector));
    }

    public static Vector2D mul(double value, Vector2D vector) {
        return new Vector2D(value * vector.x(), value * vector.y());
    }

    public static Vector2D sum(Vector2D vector1, Vector2D vector2) {
        return new Vector2D(vector1.x() + vector2.x(), vector1.y() + vector2.y());
    }

    public static Vector2D substruct(Vector2D vector1, Vector2D vector2) {
        return new Vector2D(vector1.x() - vector2.x(), vector1.y() - vector2.y());
    }

    public static Vector2D polarVector(double radius, double angle) {
        return new Vector2D(radius * Math.cos(angle), radius * Math.sin(angle));
    }

    public static Vector2D minus(Vector2D vector) {
        return new Vector2D(-vector.x(), -vector.y());
    }

    public static Vector2D rotate(Vector2D vector, double angle) {
        double c = Math.cos(angle);
        double s = Math.sin(angle);
        double x = vector.x() * c - vector.y() * s;
        double y = vector.x() * s + vector.y() * c;
        return new Vector2D(x, y);
    }

    private static double sqr(double x) {
        return x * x;
    }
}
