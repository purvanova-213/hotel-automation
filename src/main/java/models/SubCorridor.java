package models;

public class SubCorridor extends Corridor {

  private boolean occupied;

  public SubCorridor(Equipment light, Equipment ac) {
    super(light, ac);
  }

  public void markMotion()  { this.occupied = true; }
  public void markVacant()  { this.occupied = false; }
  public boolean isOccupied() { return occupied; }

}
