package sudoku.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solver {

  public static boolean solve(int[][] grid) {
    int[] cell = findEmpty(grid);
    if (cell == null) return true;
    int row = cell[0], col = cell[1];

    List<Integer> candidates = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));
    Collections.shuffle(candidates);

    for (int num : candidates) {
      if (isValid(grid, row, col, num)) {
        grid[row][col] = num;
        if (solve(grid)) return true;
        grid[row][col] = 0;
      }
    }
    return false;
  }

  public static int countSolutions(int[][] grid, int limit) {
    int[][] copy = copyGrid(grid);
    int[] count = {0};
    countSolutionsHelper(copy, count, limit);
    return count[0];
  }

  private static void countSolutionsHelper(int[][] grid, int[] count, int limit) {
    if (count[0] >= limit) return;
    int[] cell = findEmpty(grid);
    if (cell == null) {
      count[0]++;
      return;
    }
    int row = cell[0], col = cell[1];
    for (int num = 1; num <= 9; num++) {
      if (isValid(grid, row, col, num)) {
        grid[row][col] = num;
        countSolutionsHelper(grid, count, limit);
        grid[row][col] = 0;
        if (count[0] >= limit) return;
      }
    }
  }

  public static int solveAndCountBacktracks(int[][] grid) {
    int[][] copy = copyGrid(grid);
    int[] backtracks = {0};
    solveWithBacktrackCount(copy, backtracks);
    return backtracks[0];
  }

  private static boolean solveWithBacktrackCount(int[][] grid, int[] backtracks) {
    int[] cell = findEmpty(grid);
    if (cell == null) return true;
    int row = cell[0], col = cell[1];
    for (int num = 1; num <= 9; num++) {
      if (isValid(grid, row, col, num)) {
        grid[row][col] = num;
        if (solveWithBacktrackCount(grid, backtracks)) return true;
        grid[row][col] = 0;
        backtracks[0]++;
      }
    }
    return false;
  }

  private static int[] findEmpty(int[][] grid) {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        if (grid[r][c] == 0) return new int[] {r, c};
      }
    }
    return null;
  }

  static boolean isValid(int[][] grid, int row, int col, int num) {
    for (int i = 0; i < 9; i++) {
      if (grid[row][i] == num || grid[i][col] == num) return false;
    }
    int br = (row / 3) * 3, bc = (col / 3) * 3;
    for (int r = br; r < br + 3; r++) {
      for (int c = bc; c < bc + 3; c++) {
        if (grid[r][c] == num) return false;
      }
    }
    return true;
  }

  static int[][] copyGrid(int[][] grid) {
    int[][] copy = new int[9][9];
    for (int r = 0; r < 9; r++) {
      System.arraycopy(grid[r], 0, copy[r], 0, 9);
    }
    return copy;
  }
}
