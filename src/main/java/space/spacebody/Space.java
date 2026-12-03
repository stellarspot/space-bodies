package space.spacebody;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Space {
    private final List<SpaceBody> bodies;

    public Space(SpaceBody... bodies) {
        this(new ArrayList<>(Arrays.asList(bodies)));
    }

    public Space(List<SpaceBody> bodies) {
        this.bodies = bodies;
    }

    public List<SpaceBody> getBodies() {
        return bodies;
    }
}
