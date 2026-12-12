package game.view;

import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import java.util.Random;

public class DiceView {

    private static final int  SIZE       = 70;
    private static final int  DOT_RADIUS = 6;
    private static final Color DICE_BG   = Color.web("#1C0040");
    private static final Color DICE_GLOW = Color.web("#CE93D8");
    private static final Color DOT_COLOR = Color.web("#CE93D8");

    private static final double[][][] DOTS = {
        {},
        {{0.5, 0.5}},
        {{0.25, 0.25}, {0.75, 0.75}},
        {{0.25, 0.25}, {0.5, 0.5},  {0.75, 0.75}},
        {{0.25, 0.25}, {0.75, 0.25}, {0.25, 0.75}, {0.75, 0.75}},
        {{0.25, 0.25}, {0.75, 0.25}, {0.5, 0.5},  {0.25, 0.75}, {0.75, 0.75}},
        {{0.25, 0.2},  {0.75, 0.2},  {0.25, 0.5},  {0.75, 0.5},  {0.25, 0.8}, {0.75, 0.8}}
    };

    private StackPane root;
    private Canvas    canvas;
    private Timeline  rollTimeline;

    public DiceView() { buildUI(); }

    private void buildUI() {
        canvas = new Canvas(SIZE, SIZE);
        drawFace(1);

        Rectangle bg = new Rectangle(SIZE + 10, SIZE + 10);
        bg.setFill(Color.web("#0D0721"));
        bg.setArcWidth(14); bg.setArcHeight(14);
        bg.setStroke(DICE_GLOW); bg.setStrokeWidth(2);

        root = new StackPane(bg, canvas);
        root.setAlignment(Pos.CENTER);
    }

    private void drawFace(int face) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, SIZE, SIZE);
        gc.setFill(DICE_BG);
        gc.fillRoundRect(2, 2, SIZE - 4, SIZE - 4, 14, 14);
        gc.setStroke(DICE_GLOW);
        gc.setLineWidth(2);
        gc.strokeRoundRect(2, 2, SIZE - 4, SIZE - 4, 14, 14);
        if (face < 1 || face > 6) return;
        double pad  = 10;
        double area = SIZE - 2 * pad;
        gc.setFill(DOT_COLOR);
        for (double[] pos : DOTS[face]) {
            double cx = pad + pos[0] * area;
            double cy = pad + pos[1] * area;
            gc.fillOval(cx - DOT_RADIUS, cy - DOT_RADIUS, DOT_RADIUS * 2, DOT_RADIUS * 2);
        }
    }

    public void animateRoll(int result) {
        if (rollTimeline != null) rollTimeline.stop();
        rollTimeline = new Timeline();
        Random rand = new Random();
        long delay  = 0;
        for (int i = 0; i < 14; i++) {
            delay += 30 + (long)(i * i * 1.5);
            final int fake = rand.nextInt(6) + 1;
            rollTimeline.getKeyFrames().add(new KeyFrame(
                Duration.millis(delay), e -> drawFace(fake)));
        }
        rollTimeline.getKeyFrames().add(new KeyFrame(
            Duration.millis(delay + 80), e -> drawFace(result)));
        rollTimeline.play();
    }

    public void setResult(int result) { drawFace(result); }
    public StackPane getRoot() { return root; }
}
