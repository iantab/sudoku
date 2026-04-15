package sudoku;

import javafx.application.Application;
import javafx.stage.Stage;
import sudoku.model.Board;
import sudoku.model.Difficulty;
import sudoku.model.Generator;
import sudoku.ui.GameScene;
import sudoku.ui.MenuScene;

public class App extends Application {
  private Stage stage;

  @Override
  public void start(Stage primaryStage) {
    this.stage = primaryStage;
    stage.setTitle("Sudoku");
    stage.setMinWidth(540);
    stage.setMinHeight(650);
    stage.setResizable(false);
    showMenu();
    stage.show();
  }

  private void showMenu() {
    MenuScene menu = new MenuScene(this::startGame);
    stage.setScene(menu.create());
  }

  private void startGame(Difficulty difficulty) {
    Board board = Generator.generate(difficulty);
    GameScene game = new GameScene(board, difficulty, this::showMenu);
    stage.setScene(game.create());
  }

  public static void main(String[] args) {
    launch(args);
  }
}
