package models;

import java.util.List;

public class Floor {

  private List<MainCorridor> mainCorridors;
  private List<SubCorridor> subCorridors;

  public Floor(List<MainCorridor> mainCorridors, List<SubCorridor> subCorridors) {
    this.mainCorridors = mainCorridors;
    this.subCorridors = subCorridors;
  }

  public List<MainCorridor> getMainCorridors() {
    return mainCorridors;
  }

  public List<SubCorridor> getSubCorridors() {
    return subCorridors;
  }

  public int powerBudget() {
    return mainCorridors.size() * HotelConfig.MAIN_BUDGET_PER_CORRIDOR
        + subCorridors.size() * HotelConfig.SUB_BUDGET_PER_CORRIDOR;
  }

  public int powerConsumption() {
    int total = 0;
    for (MainCorridor mainCorridor : mainCorridors) {
      total += mainCorridor.powerConsumption();
    }
    for (SubCorridor subCorridor : subCorridors) {
      total += subCorridor.powerConsumption();
    }
    return total;
  }

}
