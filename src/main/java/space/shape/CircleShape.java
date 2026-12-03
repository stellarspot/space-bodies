package space.shape;

import space.math.Vector2D;

import java.util.Map;

public record CircleShape(Vector2D center, double radius, Map<String, Object> properties) implements Shape {

    public CircleShape(Vector2D center, double radius){
        this(center, radius, null);
    }
    @Override
    public Map<String, Object> getProperties() {
        return properties;
    }
}
