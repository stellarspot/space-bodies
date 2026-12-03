package space.physics.classical;

import space.math.Vector2D;
import space.math.VectorMath;
import space.physics.Physics;
import space.spacebody.Space;
import space.spacebody.SpaceBody;
import space.spacebody.SpaceBodyData;
import space.spacebody.SpaceMath;

public class ClassicalPhysics implements Physics {

    private static final double timeDelta = 0.1;

    @Override
    public void evaluate(Space space) {
        for (SpaceBody body : space.getBodies()) {
            move(body);
        }
    }

    private static void move(SpaceBody body) {

        double deltaAngle = body.getAngularVelocity() * timeDelta;
        double direction = body.getDirection() + deltaAngle;
        body.setDirection(direction);

        SpaceBodyData data = SpaceMath.getData(body);
        Vector2D centerMass = VectorMath.rotate(data.centerMass(), body.getDirection());

        Vector2D coords = body.getCoordinates();

        Vector2D rotatedCenterMass = VectorMath.rotate(centerMass, deltaAngle);
        Vector2D deltaCenterMass = VectorMath.substruct(centerMass, rotatedCenterMass);
        Vector2D rotatedCoords = VectorMath.sum(coords, deltaCenterMass);

        Vector2D deltaCoords = VectorMath.mul(timeDelta, body.getVelocity());
        Vector2D translatedCoords = VectorMath.sum(rotatedCoords, deltaCoords);

        body.setCoordinates(translatedCoords);
    }
}
