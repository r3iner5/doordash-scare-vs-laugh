package game.view;

import game.engine.Board;
import game.engine.cells.Cell;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class BoardView {

    private GridPane grid;
    private CellView[] cellViews;
    private Circle playerToken;
    private Circle opponentToken;
    private ImageView booImage;

    private int playerOldPos, playerNewPos;
    private int oppOldPos, oppNewPos;

    public BoardView() {
        grid = new GridPane();
        cellViews = new CellView[100];
        playerOldPos = playerNewPos = 0;
        oppOldPos = oppNewPos = 0;

        playerToken = new Circle(14);
        playerToken.setFill(Color.web("#FFD700"));
        playerToken.setStroke(Color.web("#CE93D8"));
        playerToken.setStrokeWidth(3);
        playerToken.setEffect(new javafx.scene.effect.Glow(0.8));

        opponentToken = new Circle(14);
        opponentToken.setFill(Color.web("#00E5FF"));
        opponentToken.setStroke(Color.web("#9C4DCC"));
        opponentToken.setStrokeWidth(3);
        opponentToken.setEffect(new javafx.scene.effect.Glow(0.8));
    }

    public void buildBoard(Board board) {
        grid.setHgap(2);
        grid.setVgap(2);
        grid.setPadding(new Insets(4));
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < 100; i++) {
            int row = i / 10;
            int col = (row % 2 == 0) ? i % 10 : 9 - (i % 10);
            Cell cell = board.getBoardCells()[row][col];
            cellViews[i] = new CellView(i, cell);
            grid.add(cellViews[i], col, 9 - row);
        }

        placeToken(playerToken, 0);
        placeToken(opponentToken, 0);
        addConveyorShimmers(board);
        addBooDoor();
    }

    public void update(Board board) {
        for (int i = 0; i < 100; i++) {
            int row = i / 10;
            int col = (row % 2 == 0) ? i % 10 : 9 - (i % 10);
            cellViews[i].refresh(board.getBoardCells()[row][col]);
        }
        moveToken(playerToken, playerOldPos, playerNewPos);
        moveToken(opponentToken, oppOldPos, oppNewPos);
    }

    public void setPlayerPositions(int oldPos, int newPos) {
        this.playerOldPos = oldPos;
        this.playerNewPos = newPos;
    }

    public void setOpponentPositions(int oldPos, int newPos) {
        this.oppOldPos = oldPos;
        this.oppNewPos = newPos;
    }

    private void placeToken(Circle token, int index) {
        CellView cell = cellViews[index];
        cell.getChildren().add(token);
        StackPane.setAlignment(token, Pos.CENTER);
    }

    private void moveToken(Circle token, int fromIdx, int toIdx) {
        if (fromIdx == toIdx) return;
        CellView from = cellViews[fromIdx];
        CellView to = cellViews[toIdx];
        from.getChildren().remove(token);

        double dx = to.getLayoutX() - from.getLayoutX();
        double dy = to.getLayoutY() - from.getLayoutY();
        TranslateTransition tt = new TranslateTransition(Duration.millis(350), token);
        tt.setByX(dx);
        tt.setByY(dy);
        tt.setInterpolator(Interpolator.EASE_BOTH);
        tt.setOnFinished(e -> snapToken(token, toIdx));
        tt.play();
    }

    private void snapToken(Circle token, int index) {
        token.setTranslateX(0);
        token.setTranslateY(0);
        CellView cell = cellViews[index];
        if (!cell.getChildren().contains(token)) {
            cell.getChildren().add(token);
            StackPane.setAlignment(token, Pos.CENTER);
        }
    }

    private void addConveyorShimmers(Board board) {
        for (int i = 0; i < 100; i++) {
            int row = i / 10;
            int col = (row % 2 == 0) ? i % 10 : 9 - (i % 10);
            if (board.getBoardCells()[row][col] instanceof game.engine.cells.ConveyorBelt) {
                shimmer(cellViews[i]);
            }
        }
    }

    private void shimmer(CellView cell) {
        Timeline tl = new Timeline(
            new KeyFrame(Duration.millis(0), new KeyValue(cell.opacityProperty(), 1.0)),
            new KeyFrame(Duration.millis(900), new KeyValue(cell.opacityProperty(), 0.55))
        );
        tl.setCycleCount(Timeline.INDEFINITE);
        tl.setAutoReverse(true);
        tl.play();
    }

    private void addBooDoor() {
        try {
            Image img = new Image(
                getClass().getResourceAsStream("/images/boo_door.jpeg"),
                CellView.SIZE - 4, CellView.SIZE - 4, true, true);
            booImage = new ImageView(img);
            booImage.setOpacity(0.85);
            CellView cell99 = cellViews[99];
            cell99.getChildren().add(booImage);
            StackPane.setAlignment(booImage, Pos.CENTER);
        } catch (Exception ignored) {}
    }

    public GridPane getRoot() {
        grid.setAlignment(Pos.CENTER);
        return grid;
    }
}