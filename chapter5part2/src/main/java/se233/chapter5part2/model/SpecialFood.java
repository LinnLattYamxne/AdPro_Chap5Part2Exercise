package se233.chapter5part2.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class SpecialFood extends Food {
    private final int points = 5;

    public SpecialFood(Point2D position) {
        super(position);
    }

    public SpecialFood() {
        super(); // use random spawning from Food
    }

    public int getPoints() {
        return points;
    }

    // For drawing in GameStage
    public Color getColor() {
        return Color.GREEN;
    }
}
