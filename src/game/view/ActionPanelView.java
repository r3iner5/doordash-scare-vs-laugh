package game.view;

import game.controller.GameController;
import game.engine.Constants;
import game.engine.monsters.Monster;
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class ActionPanelView {

    private VBox           root;
    private Label          turnLabel;
    private Button         rollBtn;
    private Button         powerupBtn;
    private Label          freezeLabel;
    private DiceView       diceView;
    private GameController controller;

    public ActionPanelView(GameController controller) {
        this.controller = controller;
        buildUI();
    }

    private void buildUI() {
        turnLabel = new Label("Turn: —");
        turnLabel.setStyle("-fx-text-fill:#CE93D8; -fx-font-size:13; -fx-font-weight:bold;");

        diceView = new DiceView();

        rollBtn = new Button("🎲  Roll Dice");
        rollBtn.getStyleClass().add("gold-button");
        rollBtn.setPrefWidth(180);
        rollBtn.setOnAction(e -> controller.onRollDice());

        powerupBtn = new Button("⚡  Use Powerup  (500)");
        powerupBtn.getStyleClass().add("gold-button");
        powerupBtn.setPrefWidth(180);
        powerupBtn.setOnAction(e -> controller.onUsePowerup());

        freezeLabel = new Label("❄ FROZEN — turn skipped");
        freezeLabel.setStyle("-fx-text-fill:#00E5FF; -fx-font-weight:bold; -fx-font-size:11;");
        freezeLabel.setWrapText(true);
        freezeLabel.setVisible(false);

        root = new VBox(10, turnLabel, diceView.getRoot(), rollBtn, powerupBtn, freezeLabel);
        root.setPadding(new Insets(10));
        root.getStyleClass().add("panel-bg");
        root.setPrefWidth(210);
        root.setAlignment(Pos.TOP_CENTER);
    }

    public void update(Monster current) {
        turnLabel.setText("👾 " + current.getName());
        rollBtn.setDisable(false);
        powerupBtn.setDisable(current.getEnergy() < Constants.POWERUP_COST);
        freezeLabel.setVisible(current.isFrozen());
    }

    public void disableAll() {
        rollBtn.setDisable(true);
        powerupBtn.setDisable(true);
    }

    public void showFreezeNotice(String name) {
        Label notice = new Label("❄  " + name + " frozen — skipping");
        notice.setStyle("-fx-background-color:#00838F; -fx-text-fill:white;"
            + "-fx-font-weight:bold; -fx-padding:6 12; -fx-background-radius:6;");
        root.getChildren().add(notice);
        FadeTransition ft = new FadeTransition(Duration.seconds(2), notice);
        ft.setFromValue(1.0); ft.setToValue(0.0);
        ft.setDelay(Duration.seconds(1));
        ft.setOnFinished(e -> root.getChildren().remove(notice));
        ft.play();
    }

    public void animateDice(int result) { diceView.animateRoll(result); }
    public VBox getRoot() { return root; }
}