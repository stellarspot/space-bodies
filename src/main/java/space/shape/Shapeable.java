package space.shape;

import java.util.List;

public interface Shapeable<T> {
    List<Shape> getShape(T value);
}
