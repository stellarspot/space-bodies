package space.spacebody;

import space.math.Vector2D;

import java.util.ArrayList;
import java.util.Arrays;

public class SpaceBodyFactory {


    public static SpaceBody createSpaceBody(
            double radius,
            Vector2D coordinates,
            double direction,
            Vector2D velocity,
            double angularVelocity,
            SpaceBodyPart... parts
    ) {

        return new SpaceBody(radius, coordinates, direction, velocity, angularVelocity, new ArrayList<>(Arrays.asList(parts)));

    }
}
