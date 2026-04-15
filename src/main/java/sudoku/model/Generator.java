package sudoku.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Generator {
  private static final Random random = new Random();

  public static Board generate(Difficulty difficulty) {
    int targetClues =
        difficulty.getMinClues()
            + random.nextInt(difficulty.getMaxClues() - difficulty.getMinClues() + 1);

    Board best = null;
    int bestDiff = Integer.MAX_VALUE;

    for (int attempt = 0; attempt < 100; attempt++) {
      int[][] grid = new int[9][9];
      Solver.solve(grid);

      int[][] puzzle = Solver.copyGrid(grid);

      List<int[]> positions = new ArrayList<>();
      for (int r = 0; r < 9; r++) {
        for (int c = 0; c < 9; c++) {
          positions.add(new int[] {r, c});
        }
      }
      Collections.shuffle(positions);

      int filled = 81;
      for (int[] pos : positions) {
        if (filled <= targetClues) break;
        int r = pos[0], c = pos[1];
        int backup = puzzle[r][c];
        puzzle[r][c] = 0;
        if (Solver.countSolutions(puzzle, 2) != 1) {
          puzzle[r][c] = backup;
        } else {
          filled--;
        }
      }

      int backtracks = Solver.solveAndCountBacktracks(puzzle);

      boolean matchesDifficulty =
          switch (difficulty) {
            case EASY -> backtracks <= 5;
            case NORMAL -> backtracks >= 10 && backtracks <= 200;
            case HARD -> backtracks >= 50;
          };

      if (matchesDifficulty) {
        return createBoard(puzzle);
      }

      int target =
          switch (difficulty) {
            case EASY -> 0;
            case NORMAL -> 50;
            case HARD -> 200;
          };
      int diff = Math.abs(backtracks - target);
      if (diff < bestDiff) {
        bestDiff = diff;
        best = createBoard(puzzle);
      }
    }

    return best;
  }

  private static Board createBoard(int[][] puzzle) {
    Board board = new Board();
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        board.setInitial(r, c, puzzle[r][c]);
      }
    }
    return board;
  }
}
