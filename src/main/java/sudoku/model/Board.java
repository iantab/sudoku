package sudoku.model;

public class Board {
  private final int[][] values = new int[9][9];
  private final boolean[][] fixed = new boolean[9][9];

  public int getValue(int row, int col) {
    return values[row][col];
  }

  public void setValue(int row, int col, int value) {
    if (!fixed[row][col]) {
      values[row][col] = value;
    }
  }

  public boolean isFixed(int row, int col) {
    return fixed[row][col];
  }

  public void setInitial(int row, int col, int value) {
    values[row][col] = value;
    fixed[row][col] = value != 0;
  }

  public boolean isComplete() {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        if (values[r][c] == 0) return false;
      }
    }
    return true;
  }

  public boolean isValid() {
    for (int i = 0; i < 9; i++) {
      if (!isGroupValid(i, 0, 0, 1) || !isGroupValid(0, i, 1, 0)) return false;
    }
    for (int br = 0; br < 3; br++) {
      for (int bc = 0; bc < 3; bc++) {
        if (!isBoxValid(br * 3, bc * 3)) return false;
      }
    }
    return true;
  }

  private boolean isGroupValid(int startRow, int startCol, int dRow, int dCol) {
    boolean[] seen = new boolean[10];
    for (int i = 0; i < 9; i++) {
      int v = values[startRow + i * dRow][startCol + i * dCol];
      if (v != 0) {
        if (seen[v]) return false;
        seen[v] = true;
      }
    }
    return true;
  }

  private boolean isBoxValid(int startRow, int startCol) {
    boolean[] seen = new boolean[10];
    for (int r = 0; r < 3; r++) {
      for (int c = 0; c < 3; c++) {
        int v = values[startRow + r][startCol + c];
        if (v != 0) {
          if (seen[v]) return false;
          seen[v] = true;
        }
      }
    }
    return true;
  }

  public boolean hasConflict(int row, int col) {
    int v = values[row][col];
    if (v == 0) return false;
    for (int i = 0; i < 9; i++) {
      if (i != col && values[row][i] == v) return true;
      if (i != row && values[i][col] == v) return true;
    }
    int br = (row / 3) * 3, bc = (col / 3) * 3;
    for (int r = br; r < br + 3; r++) {
      for (int c = bc; c < bc + 3; c++) {
        if (r != row && c != col && values[r][c] == v) return true;
      }
    }
    return false;
  }
}
