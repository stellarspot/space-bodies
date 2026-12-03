package space.spacebody;

import space.math.Vector2D;
import space.math.VectorMath;
import space.shape.*;
import space.shape.Shape;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SpaceBodyShapeable implements Shapeable<SpaceBody> {

    public static final String SHAPE_COLOR = "shape.color";

    private static Map<String, Object> getColorProps(Color color) {
        return Map.of(SHAPE_COLOR, color);
    }

    @Override
    public List<Shape> getShape(SpaceBody body) {

        List<Shape> shapes = new ArrayList<>();
        double angle = body.getDirection();

        Vector2D coords = body.getCoordinates();
        shapes.add(new CircleShape(coords, body.getRadius(), getColorProps(Color.ORANGE)));

        Vector2D direction = VectorMath.polarVector(body.getRadius(), angle);

        shapes.add(new ArrowShape(coords, direction, 5, getColorProps(Color.BLUE)));
        shapes.add(new ArrowShape(coords, VectorMath.minus(direction), getColorProps(Color.BLUE)));

        SpaceBodyData data = SpaceMath.getData(body);
        Vector2D rotatedCenterMass = VectorMath.rotate(data.centerMass(), angle);

        shapes.add(new ArrowShape(coords, rotatedCenterMass, 3, getColorProps(Color.GREEN)));

        for (SpaceBodyPart part : body.getParts()) {

            double r = part.radius();
            Vector2D position = VectorMath.rotate(part.position(), angle);
            shapes.add(new ArrowShape(coords, position));
            shapes.add(new CircleShape(VectorMath.sum(coords, position), r));
        }

        return shapes;
    }
}
