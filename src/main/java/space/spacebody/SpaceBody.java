package space.spacebody;

import space.math.Vector2D;

import java.util.List;
import java.util.Objects;

public final class SpaceBody {

    private double radius;
    private Vector2D coordinates;
    private double direction;
    private Vector2D velocity;
    private double angularVelocity;
    private List<SpaceBodyPart> parts;
    public SpaceBody(
            double radius,
            Vector2D coordinates,
            double direction,
            Vector2D velocity,
            double angularVelocity,
            List<SpaceBodyPart> parts
    ) {
        this.radius = radius;
        this.coordinates = coordinates;
        this.direction = direction;
        this.velocity = velocity;
        this.angularVelocity = angularVelocity;
        this.parts = parts;
    }


    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public Vector2D getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Vector2D coordinates) {
        this.coordinates = coordinates;
    }

    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public Vector2D getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2D velocity) {
        this.velocity = velocity;
    }

    public double getAngularVelocity() {
        return angularVelocity;
    }

    public void setAngularVelocity(double angularVelocity) {
        this.angularVelocity = angularVelocity;
    }

    public List<SpaceBodyPart> getParts() {
        return parts;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (SpaceBody) obj;
        return Objects.equals(this.coordinates, that.coordinates) &&
                Double.doubleToLongBits(this.direction) == Double.doubleToLongBits(that.direction) &&
                Objects.equals(this.velocity, that.velocity) &&
                Double.doubleToLongBits(this.angularVelocity) == Double.doubleToLongBits(that.angularVelocity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coordinates, direction, velocity, angularVelocity);
    }
}
