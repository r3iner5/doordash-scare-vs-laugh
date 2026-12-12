package game.view;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

public class EventLogView {

    private VBox       logBox = new VBox(4);
    private ScrollPane scrollPane;

    public EventLogView() {
        logBox.setStyle("-fx-background-color: #0D0721; -fx-padding:8;");
        scrollPane = new ScrollPane(logBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefSize(320, 220);
        scrollPane.setStyle("-fx-background:#0D0721; -fx-background-color:#0D0721;"
            + "-fx-border-color:#9C4DCC; -fx-border-width:1.5;"
            + "-fx-border-radius:8; -fx-background-radius:8;");
    }

    public ScrollPane getRoot() { return scrollPane; }

    public void appendEvent(String message, String hexColor) {
        Label entry = new Label("• " + message);
        entry.setWrapText(true);
        entry.setStyle("-fx-text-fill:" + hexColor + "; -fx-font-size:12;");
        logBox.getChildren().add(entry);
        Platform.runLater(() -> scrollPane.setVvalue(1.0));
    }

    public void logEnergyGain(String name, int amount) {
        appendEvent(name + " gained ⚡" + amount, AppColors.LOG_GAIN);
    }
    public void logEnergyLoss(String name, int amount) {
        appendEvent(name + " lost ⚡" + amount, AppColors.LOG_LOSS);
    }
    public void logMove(String name, int from, int to) {
        appendEvent(name + " moved " + from + " → " + to, AppColors.LOG_MOVE);
    }
    public void logCard(String cardName) {
        appendEvent("🃏 Card drawn: " + cardName, AppColors.LOG_CARD);
    }
}
