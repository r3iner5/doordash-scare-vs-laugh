package game.view;

import game.engine.Role;
import game.engine.cells.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class CellView extends StackPane {

    public static final int SIZE = 64;

    private Label indexLabel;
    private Label iconLabel;
    private Label contentLabel;

    public CellView(int index, Cell cell) {
        setPrefSize(SIZE, SIZE);
        setMinSize(SIZE, SIZE);
        setMaxSize(SIZE, SIZE);
        applyStyle(cell);

        indexLabel = new Label(String.valueOf(index));
        indexLabel.getStyleClass().add("cell-label");
        StackPane.setAlignment(indexLabel, Pos.TOP_LEFT);
        setMargin(indexLabel, new Insets(1, 0, 0, 2));

        iconLabel = new Label(getIcon(cell));
        iconLabel.setStyle("-fx-font-size:14;");
        StackPane.setAlignment(iconLabel, Pos.CENTER);

        getChildren().addAll(indexLabel, iconLabel);
        addContentLabel(cell);
    }

    private void applyStyle(Cell cell) {
        setStyle("-fx-background-color:" + getColorForCell(cell) + ";"
               + "-fx-border-color:" + getBorderForCell(cell) + ";"
               + "-fx-border-width:1;"
               + "-fx-border-radius:3;"
               + "-fx-background-radius:3;");
    }

    private String getColorForCell(Cell cell) {
        if (cell instanceof DoorCell) {
            DoorCell dc = (DoorCell) cell;
            if (dc.isActivated()) return AppColors.ACTIVATED_DOOR;
            return dc.getRole() == Role.SCARER ? AppColors.SCARER_DOOR : AppColors.LAUGHER_DOOR;
        }
        if (cell instanceof CardCell)          return AppColors.CARD_CELL;
        if (cell instanceof ConveyorBelt)      return AppColors.CONVEYOR;
        if (cell instanceof ContaminationSock) return AppColors.SOCK;
        if (cell instanceof MonsterCell)       return AppColors.MONSTER_CELL;
        return AppColors.NORMAL_CELL;
    }

    private String getBorderForCell(Cell cell) {
        if (cell instanceof DoorCell) {
            DoorCell dc = (DoorCell) cell;
            if (dc.isActivated()) return "#333333";
            return dc.getRole() == Role.SCARER ? AppColors.SCARER_DOOR_BORDER : AppColors.LAUGHER_DOOR_BORDER;
        }
        if (cell instanceof CardCell)          return AppColors.CARD_BORDER;
        if (cell instanceof ConveyorBelt)      return AppColors.CONVEYOR_BORDER;
        if (cell instanceof ContaminationSock) return AppColors.SOCK_BORDER;
        if (cell instanceof MonsterCell)       return AppColors.MONSTER_BORDER;
        return AppColors.NORMAL_BORDER;
    }

    private String getIcon(Cell cell) {
        if (cell instanceof DoorCell) {
            DoorCell dc = (DoorCell) cell;
            if (dc.isActivated()) return "🚪";
            return dc.getRole() == Role.SCARER ? "👹" : "😂";
        }
        if (cell instanceof CardCell)          return "🃏";
        if (cell instanceof ConveyorBelt)      return "⚙";
        if (cell instanceof ContaminationSock) return "🧦";
        if (cell instanceof MonsterCell)       return "👾";
        return "";
    }

    private void addContentLabel(Cell cell) {
        if (cell instanceof DoorCell) {
            DoorCell dc = (DoorCell) cell;
            contentLabel = new Label(dc.isActivated() ? "✗" : String.valueOf(dc.getEnergy()));
            String fill = dc.getRole() == Role.SCARER ? "#FF8888" : "#88FF99";
            contentLabel.setStyle("-fx-font-size:8; -fx-font-weight:bold; -fx-text-fill:" + fill + ";");
            StackPane.setAlignment(contentLabel, Pos.BOTTOM_CENTER);
            getChildren().add(contentLabel);
        } else if (cell instanceof MonsterCell) {
            MonsterCell mc = (MonsterCell) cell;
            String name = mc.getCellMonster().getName().split(" ")[0];
            contentLabel = new Label(name);
            contentLabel.setStyle("-fx-font-size:7; -fx-text-fill:#00FFCC; -fx-font-weight:bold;");
            contentLabel.setWrapText(true);
            contentLabel.setMaxWidth(SIZE - 4);
            StackPane.setAlignment(contentLabel, Pos.BOTTOM_CENTER);
            getChildren().add(contentLabel);
        }
    }

    public void refresh(Cell cell) {
        applyStyle(cell);
        iconLabel.setText(getIcon(cell));
        getChildren().removeIf(n -> n == contentLabel);
        contentLabel = null;
        addContentLabel(cell);
    }
}