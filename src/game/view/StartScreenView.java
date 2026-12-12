package game.view;

import game.controller.GameController;
import game.engine.Role;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.effect.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class StartScreenView {

    private VBox root;
    private ToggleButton scarerBtn;
    private ToggleButton laugherBtn;
    private Button startBtn;
    private Stage stage;

    public StartScreenView(Stage stage) {
        this.stage = stage;
        buildUI();
    }

    private void buildUI() {
        Text title = new Text("DooR DasH");
        title.getStyleClass().add("title-text");
        DropShadow glow = new DropShadow(30, Color.web("#CE93D8"));
        glow.setSpread(0.4);
        title.setEffect(glow);
        animateGlow(title, glow);

        Text subtitle = new Text("Scare vs Laugh Touchdown");
        subtitle.setStyle("-fx-fill:#AAAAFF; -fx-font-size:22; -fx-font-weight:bold;");

        Text tagline = new Text("\"We scare because we care.\" — Monsters Inc.");
        tagline.setStyle("-fx-fill:#888888; -fx-font-size:14; -fx-font-style:italic;");

        ImageView sulleyImg = loadImage("/images/sulley.jpeg", 120);
        ImageView mikeImg   = loadImage("/images/mike.jpeg", 100);

        HBox chars = new HBox(30, sulleyImg, new VBox(20, title, subtitle, tagline), mikeImg);
        chars.setAlignment(Pos.CENTER);

        Text chooseText = new Text("Choose Your Role:");
        chooseText.setStyle("-fx-fill:#CE93D8; -fx-font-size:18; -fx-font-weight:bold;");

        ToggleGroup roleGroup = new ToggleGroup();
        scarerBtn  = new ToggleButton("👹  SCARER");
        laugherBtn = new ToggleButton("😂  LAUGHER");
        scarerBtn.setToggleGroup(roleGroup);
        laugherBtn.setToggleGroup(roleGroup);
        scarerBtn.getStyleClass().add("toggle-scarer");
        laugherBtn.getStyleClass().add("toggle-laugher");

        HBox roleBox = new HBox(20, scarerBtn, laugherBtn);
        roleBox.setAlignment(Pos.CENTER);

        ImageView canister = loadImage("/images/canister.jpeg", 70);
        Label energyGoal = new Label("⚡ Collect 1000 Energy + reach Boo's Door to WIN!");
        energyGoal.setStyle("-fx-text-fill:#FFD700; -fx-font-size:13; -fx-font-weight:bold;");
        HBox canisterRow = new HBox(12, canister, energyGoal);
        canisterRow.setAlignment(Pos.CENTER);

        startBtn = new Button("🚪  Enter the Floor");
        startBtn.getStyleClass().add("gold-button");
        startBtn.setStyle(startBtn.getStyle() + "-fx-font-size:18; -fx-padding:14 40;");
        startBtn.disableProperty().bind(roleGroup.selectedToggleProperty().isNull());
        startBtn.setOnAction(e -> {
            ToggleButton sel = (ToggleButton) roleGroup.getSelectedToggle();
            Role role = sel.getText().contains("SCARER") ? Role.SCARER : Role.LAUGHER;
            launchGame(role);
        });

        Button howBtn = new Button("📖  How to Play");
        howBtn.setOnAction(e -> new InstructionsPanel().show());
        howBtn.setStyle("-fx-background-color:transparent; -fx-text-fill:#AAAAFF;"
            + "-fx-font-size:13; -fx-underline:true;");

        root = new VBox(22, chars, chooseText, roleBox, canisterRow, startBtn, howBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #0D0721;");
    }

    private ImageView loadImage(String path, double size) {
        try {
            Image img = new Image(
                getClass().getResourceAsStream(path), size, size, true, true);
            ImageView iv = new ImageView(img);
            iv.setPreserveRatio(true);
            return iv;
        } catch (Exception e) {
            return new ImageView();
        }
    }

    private void animateGlow(Text node, DropShadow ds) {
        Timeline tl = new Timeline(
            new KeyFrame(Duration.millis(0),    new KeyValue(ds.radiusProperty(), 20)),
            new KeyFrame(Duration.millis(1200), new KeyValue(ds.radiusProperty(), 50))
        );
        tl.setCycleCount(Timeline.INDEFINITE);
        tl.setAutoReverse(true);
        tl.play();
    }

    private void launchGame(Role role) {
        GameController  controller   = new GameController();
        BoardView       boardView    = new BoardView();
        MonsterCardView playerCard   = new MonsterCardView();
        MonsterCardView opponentCard = new MonsterCardView();
        ActionPanelView actionPanel  = new ActionPanelView(controller);
        EventLogView    eventLog     = new EventLogView();
        CardPopup       cardPopup    = new CardPopup();
        WinScreenView   winScreen    = new WinScreenView(stage);

        controller.setViews(boardView, playerCard, opponentCard,
                            actionPanel, eventLog, cardPopup, winScreen);

        HBox monsterPanels = new HBox(12, playerCard.getRoot(), opponentCard.getRoot());
        monsterPanels.setAlignment(Pos.CENTER);
        monsterPanels.setPadding(new Insets(6));

        VBox rightPanel = new VBox(12, actionPanel.getRoot(), eventLog.getRoot());
        rightPanel.setPadding(new Insets(8));
        rightPanel.setPrefWidth(230);
        rightPanel.setAlignment(Pos.TOP_CENTER);
        rightPanel.setStyle("-fx-background-color:#0D0721;");

        BorderPane gameRoot = new BorderPane();
        gameRoot.setStyle("-fx-background-color:#0D0721;");
        gameRoot.setTop(monsterPanels);
        gameRoot.setCenter(boardView.getRoot());
        gameRoot.setRight(rightPanel);

        winScreen.setPrefSize(1280, 800);
        winScreen.setVisible(false);

        StackPane root = new StackPane(gameRoot, cardPopup, winScreen);

        try {
            controller.startGame(role);
            stage.getScene().setRoot(root);
        } catch (Exception ex) {
            ex.printStackTrace();
            controller.showAlert("Error", ex.getMessage());
        }
    }

    public VBox getRoot() { return root; }
}