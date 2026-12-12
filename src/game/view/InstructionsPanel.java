package game.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class InstructionsPanel {

    public void show() {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("How to Play — DooR DasH");
        stage.setResizable(false);

        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setStyle("-fx-background-color:#0D0721;");

        content.getChildren().addAll(
            title("🚪 How to Play DooR DasH"),
            heading("🎯  Objective"),
            text("Reach cell 99 (Boo's Door) with at least 1000 energy to WIN!"),

            heading("🗺️  Cell Types"),
            text("👾 Normal — nothing happens."),
            text("👹 SCARER Door — red cells. Matching role gains energy; wrong role loses it."),
            text("😂 LAUGHER Door — green cells. Same rule for Laughers."),
            text("🃏 Card Cell — orange. Draw a random card."),
            text("⚙️ Conveyor Belt — cyan. Auto-moves you forward."),
            text("🧦 Contamination Sock — purple. Moves you backward, drains 100 energy."),
            text("👾 Monster Cell — teal. Interact with a stationed monster."),

            heading("🚪  Doors"),
            text("Role match: you AND your entire team gain the door's energy."),
            text("Role mismatch: you AND your entire team lose the door's energy."),
            text("Doors are exhausted after first use. Shield blocks loss but keeps door active."),

            heading("🧦  Contamination Socks"),
            text("Landing drains 100 energy AND moves you backward. Shield blocks energy drain, not movement."),

            heading("👾  Monster Cells"),
            text("Same role as stationed monster → your powerup fires for free!"),
            text("Different role → if you have more energy, energies are SWAPPED."),

            heading("🃏  Cards"),
            text("Swapper: swap positions with opponent (if behind)."),
            text("Energy Steal: steal energy. Shield can block."),
            text("Shield: block next negative effect. Removes opponent's shield."),
            text("Start Over: sends player or opponent back to cell 0."),
            text("Confusion: swaps both roles for N turns."),

            heading("⚡  Powerups (costs 500 energy)"),
            text("Dasher — ⚡ Momentum Rush: 3× speed for 3 turns."),
            text("Dynamo — ❄ Screech Freeze: opponent skips their next turn."),
            text("MultiTasker — 🎯 Focus Mode: normal speed for 2 turns."),
            text("Schemer — 🕷 Chain Attack: steals 10 energy from EVERY other monster (ignores shield)."),

            heading("🏆  Win Condition"),
            text("Position = cell 99 AND energy ≥ 1000 at the same time. Good luck!")
        );

        Button closeBtn = new Button("🚪  Back to Monstropolis");
        closeBtn.getStyleClass().add("gold-button");
        closeBtn.setOnAction(e -> stage.close());

        VBox wrapper = new VBox(16, content, closeBtn);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setStyle("-fx-background-color:#0D0721; -fx-padding:10;");

        ScrollPane sp = new ScrollPane(wrapper);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background:#0D0721;");

        Scene scene = new Scene(sp, 620, 540);
        scene.getStylesheets().add(
            getClass().getResource("/styles/main.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }

    private Text title(String t) {
        Text tx = new Text(t);
        tx.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        tx.setStyle("-fx-fill:#CE93D8;");
        return tx;
    }
    private Text heading(String t) {
        Text tx = new Text(t);
        tx.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        tx.setStyle("-fx-fill:#FFD700;");
        return tx;
    }
    private Text text(String t) {
        Text tx = new Text("   " + t);
        tx.setFont(Font.font("Arial", 13));
        tx.setStyle("-fx-fill:#CCCCCC;");
        tx.setWrappingWidth(560);
        return tx;
    }
}
