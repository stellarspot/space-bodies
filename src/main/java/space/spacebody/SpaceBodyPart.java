package space.spacebody;

import space.math.Vector2D;

import java.util.Objects;

public final class SpaceBodyPart {

    private double radius;
    private double mass;
    private final Vector2D position;

    public SpaceBodyPart(
            double radius,
            double mass,
            Vector2D position
    ) {
        this.radius = radius;
        this.mass = mass;
        this.position = position;
    }

    public double radius() {
        return radius;
    }

    public double mass() {
        return mass;
    }

    public Vector2D position() {
        return position;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (SpaceBodyPart) obj;
        return Double.doubleToLongBits(this.mass) == Double.doubleToLongBits(that.mass) &&
                Objects.equals(this.radius, that.radius);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mass, radius);
    }

    @Override
    public String toString() {
        return "SpaceBodyPart[" +
                "mass=" + mass + ", " +
                "radius=" + radius + ']';
    }

}
