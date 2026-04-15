package sudoku.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class CellView extends StackPane {
  private final Label label = new Label();
  private final int row;
  private final int col;

  public CellView(int row, int col) {
    this.row = row;
    this.col = col;

    label.setAlignment(Pos.CENTER);
    getChildren().add(label);
    getStyleClass().add("cell");

    setPrefSize(50, 50);
    setMinSize(50, 50);
    setMaxSize(50, 50);
  }

  public int getRow() {
    return row;
  }

  public int getCol() {
    return col;
  }

  public void setNumber(int value) {
    label.setText(value == 0 ? "" : String.valueOf(value));
  }

  public void setFixed(boolean fixed) {
    if (fixed) {
      getStyleClass().add("cell-fixed");
    } else {
      getStyleClass().remove("cell-fixed");
    }
  }

  public void setSelected(boolean selected) {
    if (selected) {
      if (!getStyleClass().contains("cell-selected")) getStyleClass().add("cell-selected");
    } else {
      getStyleClass().remove("cell-selected");
    }
  }

  public void setConflict(boolean conflict) {
    if (conflict) {
      if (!getStyleClass().contains("cell-conflict")) getStyleClass().add("cell-conflict");
    } else {
      getStyleClass().remove("cell-conflict");
    }
  }
}
