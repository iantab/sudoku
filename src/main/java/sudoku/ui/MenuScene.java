package sudoku.ui;

import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import sudoku.model.Difficulty;

public class MenuScene {
  private final Consumer<Difficulty> onStart;

  public MenuScene(Consumer<Difficulty> onStart) {
    this.onStart = onStart;
  }

  public Scene create() {
    VBox root = new VBox(20);
    root.setAlignment(Pos.CENTER);
    root.setPadding(new Insets(60, 40, 60, 40));
    root.getStyleClass().add("menu-root");

    Label title = new Label("SUDOKU");
    title.getStyleClass().add("menu-title");

    Label subtitle = new Label("Select Difficulty");
    subtitle.getStyleClass().add("menu-subtitle");

    VBox buttons = new VBox(12);
    buttons.setAlignment(Pos.CENTER);
    for (Difficulty diff : Difficulty.values()) {
      Button btn = new Button(diff.displayName());
      btn.getStyleClass().add("menu-btn");
      btn.setOnAction(e -> onStart.accept(diff));
      buttons.getChildren().add(btn);
    }

    root.getChildren().addAll(title, subtitle, buttons);

    Scene scene = new Scene(root, 540, 650);
    scene.getStylesheets().add(getClass().getResource("/sudoku/style.css").toExternalForm());
    return scene;
  }
}
