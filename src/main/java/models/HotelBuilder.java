package models;

import java.util.ArrayList;
import java.util.List;

public final class HotelBuilder {

  private HotelBuilder() {}

  public static MainCorridor mainCorridor() {
    return new MainCorridor(
        new Equipment(EquipmentType.LIGHT, HotelConfig.LIGHT_POWER),
        new Equipment(EquipmentType.AC, HotelConfig.MAIN_AC_POWER));
  }

  public static SubCorridor subCorridor() {
    return new SubCorridor(
        new Equipment(EquipmentType.LIGHT, HotelConfig.LIGHT_POWER),
        new Equipment(EquipmentType.AC, HotelConfig.SUB_AC_POWER));
  }

  public static Floor floor(int mainCount, int subCount) {
    List<MainCorridor> mains = new ArrayList<>();
    for (int i = 0; i < mainCount; i++) {
      mains.add(mainCorridor());
    }
    List<SubCorridor> subs = new ArrayList<>();
    for (int i = 0; i < subCount; i++) {
      subs.add(subCorridor());
    }
    return new Floor(mains, subs);
  }

  public static Hotel hotel(int floors, int mainCount, int subCount) {
    List<Floor> floorList = new ArrayList<>();
    for (int f = 0; f < floors; f++) {
      floorList.add(floor(mainCount, subCount));
    }
    return new Hotel(floorList);
  }
}
