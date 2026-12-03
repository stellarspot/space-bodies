package space.spacebody;

import space.math.Vector2D;
import space.math.VectorMath;

public class SpaceMath {

    public static SpaceBodyData getData(SpaceBody body) {
        double mass = 0;
        Vector2D centerMass = Vector2D.ZERO;

        for (SpaceBodyPart part : body.getParts()) {
            double m = part.mass();
            mass += m;
            centerMass = VectorMath.sum(centerMass, VectorMath.mul(m, part.position()));
        }
        centerMass = VectorMath.mul(1.0 / mass, centerMass);

        SpaceBodyData data = new SpaceBodyData(mass, centerMass);
        return data;
    }
}
