package controller;

public class MotionEvent {

  private final int floor;
  private final int subCorridor;
  private final boolean motion;

  public MotionEvent(int floor, int subCorridor, boolean motion) {
    this.floor = floor;
    this.subCorridor = subCorridor;
    this.motion = motion;
  }

  public int getFloor() { return floor; }
  public int getSubCorridor() { return subCorridor; }
  public boolean hasMotion() { return motion; }

}
