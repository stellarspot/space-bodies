package space.sample;

import space.math.Vector2D;
import space.math.VectorMath;
import space.shape.ArrowShape;
import space.shape.CircleShape;
import space.shape.LineShape;
import space.shape.Shape;
import space.shape.Shapeable;
import space.spacebody.Space;
import space.spacebody.SpaceBody;
import space.spacebody.SpaceBodyShapeable;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;
import java.util.Map;
import javax.swing.JPanel;
import javax.swing.Timer;

public class SpaceCanvas extends JPanel {

    private final Shapeable<SpaceBody> shapeable;
    private final Space space;

    public SpaceCanvas(Space space, Shapeable<SpaceBody> shapeable) {
        this.space = space;
        this.shapeable = shapeable;
        Timer timer = new Timer(16, e -> {
            repaint();
        });
        timer.start();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        this.paint((Graphics2D) g, space);
    }

    private void paint(Graphics2D g, Space space) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.scale(1.0, -1.0);
        g.translate(getWidth() / 2, -getHeight() / 2);
        drawCoordinates(g);
        for (SpaceBody body : space.getBodies()) {
            paint(g, body);
        }
    }

    private void paint(Graphics2D g, SpaceBody body) {

        List<Shape> shapes = shapeable.getShape(body);

        for (Shape shape : shapes.reversed()) {

            Map<String, Object> props = shape.getProperties();
            Color color = getPropColor(props, Color.BLACK);
            g.setColor(color);
            switch (shape) {
                case LineShape line -> {
                    // TBD
                }
                case ArrowShape arrow -> {
                    drawVector(g, arrow.start(), arrow.arrow(), arrow.radius());
                }
                case CircleShape circle -> {
                    drawCircle(g, circle.center(), circle.radius());

                }
            }
        }
    }

    private void drawVector(Graphics2D g, Vector2D vector, Vector2D vectorTranslation, double radius) {
        int r = toInt(radius);
        Vector2D vectorEnd = VectorMath.sum(vector, vectorTranslation);
        int x1 = toInt(vector.x());
        int y1 = toInt(vector.y());
        int x2 = toInt(vectorEnd.x());
        int y2 = toInt(vectorEnd.y());
        drawVector(g, x1, y1, x2, y2, r);
    }

    private void drawVector(Graphics2D g, int x1, int y1, int x2, int y2, int r) {
        g.drawLine(x1, y1, x2, y2);
        if (r > 0) {
            g.fillOval(x2 - r, y2 - r, 2 * r, 2 * r);
        }
    }

    private void drawCircle(Graphics2D g, Vector2D center, double radius) {
        int r = toInt(radius);
        int x = toInt(center.x());
        int y = toInt(center.y());
        g.drawOval(x - r, y - r, 2 * r, 2 * r);
    }

    private void drawCoordinates(Graphics2D g) {
        g.setColor(Color.BLUE);
        int r = 5;
        int w = getWidth() / 2 - 2 * r;
        int h = getHeight() / 2 - 2 * r;

        g.drawLine(-w, 0, w, 0);
        g.drawLine(0, -h, 0, h);
        g.fillOval(w, -r, 2 * r, 2 * r);
        g.fillOval(-r, h, 2 * r, 2 * r);
    }

    private int toInt(double x) {
        return (int) Math.round(x);
    }

    private static Color getPropColor(Map<String, Object> props, Color defaultColor) {
        if (props == null) return defaultColor;
        Color color = (Color) props.get(SpaceBodyShapeable.SHAPE_COLOR);
        return color == null ? defaultColor : color;
    }
}
