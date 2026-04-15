package sudoku.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import sudoku.model.Board;
import sudoku.model.Difficulty;

public class GameScene {
  private final Board board;
  private final Difficulty difficulty;
  private final Runnable onNewGame;
  private final CellView[][] cells = new CellView[9][9];
  private int selectedRow = -1;
  private int selectedCol = -1;

  public GameScene(Board board, Difficulty difficulty, Runnable onNewGame) {
    this.board = board;
    this.difficulty = difficulty;
    this.onNewGame = onNewGame;
  }

  public Scene create() {
    BorderPane root = new BorderPane();
    root.getStyleClass().add("root");

    // Top toolbar
    HBox toolbar = new HBox(15);
    toolbar.setAlignment(Pos.CENTER);
    toolbar.setPadding(new Insets(15, 20, 10, 20));
    Button newGameBtn = new Button("New Game");
    newGameBtn.getStyleClass().add("toolbar-btn");
    newGameBtn.setOnAction(e -> onNewGame.run());
    Label diffLabel = new Label(difficulty.displayName());
    diffLabel.getStyleClass().add("diff-label");
    toolbar.getChildren().addAll(newGameBtn, diffLabel);
    root.setTop(toolbar);

    // Grid
    GridPane grid = new GridPane();
    grid.setAlignment(Pos.CENTER);
    grid.getStyleClass().add("grid");
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        CellView cell = new CellView(r, c);
        cell.setNumber(board.getValue(r, c));
        cell.setFixed(board.isFixed(r, c));
        cell.setOnMouseClicked(e -> selectCell(cell.getRow(), cell.getCol()));
        cells[r][c] = cell;
        grid.add(cell, c, r);
        int right = (c == 2 || c == 5) ? 3 : 0;
        int bottom = (r == 2 || r == 5) ? 3 : 0;
        GridPane.setMargin(cell, new Insets(0, right, bottom, 0));
      }
    }
    root.setCenter(grid);

    // Bottom digit buttons
    HBox digitBar = new HBox(6);
    digitBar.setAlignment(Pos.CENTER);
    digitBar.setPadding(new Insets(10, 20, 20, 20));
    for (int d = 1; d <= 9; d++) {
      final int digit = d;
      Button btn = new Button(String.valueOf(d));
      btn.getStyleClass().add("digit-btn");
      btn.setOnAction(e -> placeDigit(digit));
      digitBar.getChildren().add(btn);
    }
    Button eraseBtn = new Button("Erase");
    eraseBtn.getStyleClass().add("erase-btn");
    eraseBtn.setOnAction(e -> placeDigit(0));
    digitBar.getChildren().add(eraseBtn);
    root.setBottom(digitBar);

    Scene scene = new Scene(root, 540, 650);
    scene.getStylesheets().add(getClass().getResource("/sudoku/style.css").toExternalForm());

    scene.addEventFilter(
        KeyEvent.KEY_PRESSED,
        e -> {
          switch (e.getCode()) {
            case DIGIT1, NUMPAD1 -> placeDigit(1);
            case DIGIT2, NUMPAD2 -> placeDigit(2);
            case DIGIT3, NUMPAD3 -> placeDigit(3);
            case DIGIT4, NUMPAD4 -> placeDigit(4);
            case DIGIT5, NUMPAD5 -> placeDigit(5);
            case DIGIT6, NUMPAD6 -> placeDigit(6);
            case DIGIT7, NUMPAD7 -> placeDigit(7);
            case DIGIT8, NUMPAD8 -> placeDigit(8);
            case DIGIT9, NUMPAD9 -> placeDigit(9);
            case DELETE, BACK_SPACE -> placeDigit(0);
            default -> {}
          }
        });

    updateConflicts();
    return scene;
  }

  private void selectCell(int row, int col) {
    if (selectedRow >= 0 && selectedCol >= 0) {
      cells[selectedRow][selectedCol].setSelected(false);
    }
    if (!board.isFixed(row, col)) {
      selectedRow = row;
      selectedCol = col;
      cells[row][col].setSelected(true);
    } else {
      selectedRow = -1;
      selectedCol = -1;
    }
  }

  private void placeDigit(int digit) {
    if (selectedRow < 0 || selectedCol < 0) return;
    board.setValue(selectedRow, selectedCol, digit);
    cells[selectedRow][selectedCol].setNumber(digit);
    updateConflicts();

    if (board.isComplete() && board.isValid()) {
      cells[selectedRow][selectedCol].setSelected(false);
      selectedRow = -1;
      selectedCol = -1;
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
      alert.setTitle("Congratulations!");
      alert.setHeaderText(null);
      alert.setContentText("You solved the puzzle!");
      alert.showAndWait();
    }
  }

  private void updateConflicts() {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        cells[r][c].setConflict(board.hasConflict(r, c));
      }
    }
  }
}
