package space.math;

public record Vector2D(double x, double y) {
    public static final Vector2D ZERO = new Vector2D(0, 0);
}
