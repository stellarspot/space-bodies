package space.shape;

import space.math.Vector2D;

import java.util.Map;

public record ArrowShape(Vector2D start, Vector2D arrow, double radius,
                         Map<String, Object> properties) implements Shape {

    public ArrowShape(Vector2D start, Vector2D arrow, double radius) {
        this(start, arrow, radius, null);
    }

    public ArrowShape(Vector2D start, Vector2D arrow, Map<String, Object> properties) {
        this(start, arrow, 0, properties);
    }

    public ArrowShape(Vector2D start, Vector2D arrow) {
        this(start, arrow, 0);
    }

    @Override
    public Map<String, Object> getProperties() {
        return properties;
    }
}
