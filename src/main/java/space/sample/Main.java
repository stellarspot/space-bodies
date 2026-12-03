package space.sample;

import space.math.Vector2D;
import space.physics.Physics;
import space.physics.classical.ClassicalPhysics;
import space.spacebody.*;

import javax.swing.*;

public class Main {

    public static void main(String[] args) throws Exception {
        SpaceBody spaceBody1 = SpaceBodyFactory.createSpaceBody(
                100,
                new Vector2D(200, 150),
                Math.PI / 4,
                new Vector2D(0, 0),
                0.3,
                new SpaceBodyPart(20, 200, new Vector2D(0, 90)),
                new SpaceBodyPart(10, 100, new Vector2D(0, -90))
        );

        SpaceBody spaceBody2 = SpaceBodyFactory.createSpaceBody(
                80,
                new Vector2D(-100, 100),
                Math.PI / 8,
                new Vector2D(5, 2),
                0.2,
                new SpaceBodyPart(10, 100, new Vector2D(60, 60))
        );

        SpaceBody spaceBody3 = SpaceBodyFactory.createSpaceBody(
                100,
                new Vector2D(200, -120),
                Math.PI / 3,
                new Vector2D(0, 0),
                0.1,
                new SpaceBodyPart(10, 100, new Vector2D(-20, 70)),
                new SpaceBodyPart(10, 100, new Vector2D(-20, -70)),
                new SpaceBodyPart(10, 100, new Vector2D(80, 0))
        );

        final Space space = new Space(spaceBody1, spaceBody2, spaceBody3);

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Bodies");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 800);
            SpaceCanvas canvas = new SpaceCanvas(space, new SpaceBodyShapeable());
            frame.getContentPane().add(canvas);
            frame.setVisible(true);
        });

        Physics physics = new ClassicalPhysics();

        while (true) {
            physics.evaluate(space);
            Thread.sleep(32);
        }
    }
}
