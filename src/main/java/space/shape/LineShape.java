package space.shape;

import space.math.Vector2D;

import java.util.Map;

public record LineShape(Vector2D point1, Vector2D point2, Map<String, Object> properties) implements Shape {

    public LineShape(Vector2D point1, Vector2D point2){
        this(point1, point2, null);
    }

    @Override
    public Map<String, Object> getProperties() {
        return properties;
    }
}
