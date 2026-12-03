package space.shape;

import java.util.Map;

public sealed interface Shape permits CircleShape, LineShape, ArrowShape {
    Map<String, Object> getProperties();
}