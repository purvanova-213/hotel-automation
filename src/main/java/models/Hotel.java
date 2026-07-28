package models;

import java.util.List;

public class Hotel {

  private List<Floor> floors;

  public Hotel(List<Floor> floors) {
    this.floors = floors;
  }

  public List<Floor> getFloors() {
    return floors;
  }


  public void applyMotion(int floor, int subCorridor, boolean motion) {
    SubCorridor target = floors.get(floor - 1).getSubCorridors().get(subCorridor - 1);
    if (motion) {
      target.markMotion();
    } else {
      target.markVacant();
    }
  }

}
