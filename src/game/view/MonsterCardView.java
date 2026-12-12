package game.view;

import game.engine.monsters.Monster;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import java.util.HashMap;
import java.util.Map;

public class MonsterCardView {

    private VBox root;
    private Label nameLabel;
    private Label typeLabel;
    private Label origRoleLabel;
    private Label currRoleLabel;
    private Label posLabel;
    private ProgressBar energyBar;
    private Label energyLabel;
    private HBox badgeBox;
    private ImageView portrait;

    private static final Map<String, String> IMG;
    static {
        IMG = new HashMap<>();
        IMG.put("James",   "/images/sulley.jpeg");
        IMG.put("Mike",    "/images/mike.jpeg");
        IMG.put("Randall", "/images/randall.jpeg");
        IMG.put("Celia",   "/images/celia.jpeg");
        IMG.put("Roz",     "/images/roz.jpeg");
        IMG.put("Henry",   "/images/waternoose.jpeg");
    }

    public MonsterCardView() { buildUI(); }

    private void buildUI() {
        portrait = new ImageView();
        portrait.setFitWidth(50);
        portrait.setFitHeight(50);
        portrait.setPreserveRatio(true);
        Circle clip = new Circle(25, 25, 25);
        portrait.setClip(clip);
        StackPane portraitPane = new StackPane(portrait);
        portraitPane.setPrefSize(50, 50);

        nameLabel = new Label("—");
        nameLabel.setStyle("-fx-text-fill:#CE93D8; -fx-font-size:13; -fx-font-weight:bold;");

        typeLabel = new Label("—");
        typeLabel.setStyle("-fx-text-fill:#AAAAAA; -fx-font-size:10;");

        origRoleLabel = new Label("—");
        origRoleLabel.setStyle("-fx-text-fill:#CCCCCC; -fx-font-size:10;");

        currRoleLabel = new Label("—");
        currRoleLabel.setStyle("-fx-text-fill:#FFFFFF; -fx-font-size:10;");

        energyBar = new ProgressBar(0);
        energyBar.setPrefWidth(160);
        energyBar.setPrefHeight(10);
        energyBar.setStyle("-fx-accent:#CE93D8;");

        energyLabel = new Label("⚡ 0");
        energyLabel.setStyle("-fx-text-fill:#FFD700; -fx-font-size:10; -fx-font-weight:bold;");

        posLabel = new Label("📍 Cell 0");
        posLabel.setStyle("-fx-text-fill:#AADDFF; -fx-font-size:10;");

        badgeBox = new HBox(4);
        badgeBox.setAlignment(Pos.CENTER_LEFT);

        HBox header = new HBox(8, portraitPane,
            new VBox(2, nameLabel, typeLabel, origRoleLabel, currRoleLabel));
        header.setAlignment(Pos.CENTER_LEFT);

        root = new VBox(4, header, energyBar, energyLabel, posLabel, badgeBox);
        root.setPadding(new Insets(8));
        root.getStyleClass().add("panel-bg");
        root.setPrefWidth(210);
    }

    public void update(Monster m) {
        nameLabel.setText(m.getName());
        typeLabel.setText("🏷 " + m.getClass().getSimpleName());
        origRoleLabel.setText("Orig: " + m.getOriginalRole());
        currRoleLabel.setText("Curr: " + m.getRole());

        if (m.isConfused())
            currRoleLabel.setStyle("-fx-text-fill:#FF7043; -fx-font-weight:bold; -fx-font-size:10;");
        else
            currRoleLabel.setStyle("-fx-text-fill:#FFFFFF; -fx-font-size:10;");

        energyBar.setProgress(Math.min(m.getEnergy() / 1000.0, 1.0));
        energyLabel.setText("⚡ " + m.getEnergy());
        posLabel.setText("📍 Cell " + m.getPosition());
        badgeBox.getChildren().setAll(StatusBadges.buildBadges(m));

        String key = m.getName().split(" ")[0];
        String path = IMG.getOrDefault(key, null);
        if (path != null) {
            try {
                Image img = new Image(getClass().getResourceAsStream(path), 50, 50, true, true);
                portrait.setImage(img);
            } catch (Exception ignored) {}
        }
    }

    public VBox getRoot() { return root; }
}
