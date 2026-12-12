package game.view;

import game.engine.cards.Card;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class CardPopup extends AnchorPane {

    private Label cardNameLabel;
    private Label effectLabel;
    private VBox  popup;

    public CardPopup() { buildUI(); setVisible(false); }

    private void buildUI() {
        cardNameLabel = new Label();
        cardNameLabel.setStyle(
            "-fx-font-size:20; -fx-font-weight:bold; -fx-text-fill:#FFD700; -fx-wrap-text:true;");
        cardNameLabel.setWrapText(true);

        Label cardIcon = new Label("🃏");
        cardIcon.setStyle("-fx-font-size:40;");

        effectLabel = new Label();
        effectLabel.setStyle("-fx-font-size:14; -fx-text-fill:#EEEEEE; -fx-wrap-text:true;");
        effectLabel.setWrapText(true);
        effectLabel.setMaxWidth(260);

        Button dismissBtn = new Button("✅  Got it!");
        dismissBtn.getStyleClass().add("gold-button");
        dismissBtn.setOnAction(e -> hide());

        popup = new VBox(14, cardIcon, cardNameLabel, effectLabel, dismissBtn);
        popup.setAlignment(Pos.CENTER);
        popup.setPadding(new Insets(24));
        popup.setStyle(
            "-fx-background-color:#1A0A2E;"
          + "-fx-border-color:#CE93D8;"
          + "-fx-border-width:2;"
          + "-fx-border-radius:14;"
          + "-fx-background-radius:14;"
          + "-fx-effect: dropshadow(gaussian,#9C4DCC,20,0.4,0,0);");
        popup.setMaxWidth(300);

        AnchorPane.setTopAnchor(popup, 160.0);
        AnchorPane.setRightAnchor(popup, 16.0);
        getChildren().add(popup);
    }

    public void show(Card card) {
        cardNameLabel.setText(card.getName());
        effectLabel.setText(card.getDescription());
        setVisible(true);
        TranslateTransition tt = new TranslateTransition(Duration.millis(280), popup);
        tt.setFromX(350); tt.setToX(0); tt.play();
    }

    public void hide() {
        TranslateTransition tt = new TranslateTransition(Duration.millis(220), popup);
        tt.setFromX(0); tt.setToX(350);
        tt.setOnFinished(e -> setVisible(false)); tt.play();
    }
}
