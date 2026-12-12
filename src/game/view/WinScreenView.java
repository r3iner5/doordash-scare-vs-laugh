package game.view;

import game.engine.monsters.Monster;
import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Random;

public class WinScreenView extends StackPane {

    private Label  winnerLabel;
    private Label  playerEnergyLabel;
    private Label  oppEnergyLabel;
    private Stage  stage;

    public WinScreenView(Stage stage) {
        this.stage = stage;
        buildUI();
        setVisible(false);
    }

    private void buildUI() {
        setStyle("-fx-background-color: rgba(13,7,33,0.92);");

        Label titleLabel = new Label("🚪  YOU MADE IT TO BOO'S DOOR!");
        titleLabel.setStyle(
            "-fx-font-size:26; -fx-font-weight:bold; -fx-text-fill:#CE93D8;");
        titleLabel.setWrapText(true);

        ImageView booImg = new ImageView();
        try {
            Image img = new Image(
                getClass().getResourceAsStream("/images/boo.jpeg"), 120, 120, true, true);
            booImg.setImage(img);
        } catch (Exception ignored) {}

        winnerLabel = new Label();
        winnerLabel.setStyle(
            "-fx-font-size:22; -fx-font-weight:bold; -fx-text-fill:#FFD700;");
        winnerLabel.setWrapText(true);

        playerEnergyLabel = new Label();
        playerEnergyLabel.setStyle("-fx-font-size:15; -fx-text-fill:#BBBBBB;");

        oppEnergyLabel = new Label();
        oppEnergyLabel.setStyle("-fx-font-size:15; -fx-text-fill:#BBBBBB;");

        Button playAgainBtn = new Button("🔄  Play Again");
        playAgainBtn.getStyleClass().add("gold-button");
        playAgainBtn.setOnAction(e -> {
            setVisible(false);
            StartScreenView startScreen = new StartScreenView(stage);
            stage.getScene().setRoot(startScreen.getRoot());
        });

        VBox panel = new VBox(16,
            booImg, titleLabel, winnerLabel,
            playerEnergyLabel, oppEnergyLabel, playAgainBtn);
        panel.setAlignment(Pos.CENTER);
        panel.setStyle(
            "-fx-background-color:#1A0A2E;"
          + "-fx-padding:40;"
          + "-fx-border-color:#CE93D8;"
          + "-fx-border-width:2.5;"
          + "-fx-border-radius:14;"
          + "-fx-background-radius:14;");
        panel.setMaxWidth(500);
        panel.setMaxHeight(450);

        getChildren().add(panel);
        setAlignment(Pos.CENTER);
    }

    public void show(Monster winner, Monster p, Monster opp) {
        winnerLabel.setText("🏆  " + winner.getName()
            + " (" + winner.getOriginalRole() + ") WINS!");
        playerEnergyLabel.setText("⚡ " + p.getName() + ": " + p.getEnergy() + " energy");
        oppEnergyLabel.setText("⚡ " + opp.getName() + ": " + opp.getEnergy() + " energy");
        setVisible(true);
        burstCircles();
    }

    private void burstCircles() {
        Random rand = new Random();
        String[] colors = {"#CE93D8","#FFD700","#00E5FF","#FF6D00","#7CFC00"};
        for (int i = 0; i < 20; i++) {
            Circle c = new Circle(rand.nextInt(12) + 4);
            c.setFill(Color.web(colors[rand.nextInt(colors.length)]));
            c.setTranslateX((rand.nextDouble() - 0.5) * 600);
            c.setTranslateY((rand.nextDouble() - 0.5) * 400);
            c.setScaleX(0); c.setScaleY(0);
            getChildren().add(c);

            ScaleTransition st = new ScaleTransition(
                Duration.millis(300 + rand.nextInt(400)), c);
            st.setDelay(Duration.millis(rand.nextInt(500)));
            st.setFromX(0); st.setFromY(0);
            st.setToX(1);   st.setToY(1);

            FadeTransition ft = new FadeTransition(Duration.seconds(2), c);
            ft.setFromValue(1.0); ft.setToValue(0.0);
            ft.setDelay(Duration.millis(800));
            ft.setOnFinished(e -> getChildren().remove(c));

            st.play(); ft.play();
        }
    }

    public void hide() {
        setVisible(false);
        getChildren().removeIf(n -> n instanceof Circle);
    }
}