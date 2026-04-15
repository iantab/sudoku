package sudoku.model;

public enum Difficulty {
  EASY(36, 40, 0),
  NORMAL(30, 35, 50),
  HARD(25, 29, 200);

  private final int minClues;
  private final int maxClues;
  private final int minBacktracks;

  Difficulty(int minClues, int maxClues, int minBacktracks) {
    this.minClues = minClues;
    this.maxClues = maxClues;
    this.minBacktracks = minBacktracks;
  }

  public int getMinClues() {
    return minClues;
  }

  public int getMaxClues() {
    return maxClues;
  }

  public int getMinBacktracks() {
    return minBacktracks;
  }

  public String displayName() {
    return name().charAt(0) + name().substring(1).toLowerCase();
  }
}
