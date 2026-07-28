package controller;

import java.util.List;

import models.Floor;
import models.Hotel;
import models.MainCorridor;
import models.SubCorridor;

public class HotelPrinter {

  public void print(Hotel hotel) {
    List<Floor> floors = hotel.getFloors();

    for (int f = 0; f < floors.size(); f++) {
      Floor floor = floors.get(f);
      System.out.println("Floor " + (f + 1));

      List<MainCorridor> mainCorridors = floor.getMainCorridors();
      for (int i = 0; i < mainCorridors.size(); i++) {
        MainCorridor corridor = mainCorridors.get(i);
        System.out.println("Main corridor " + (i + 1)
            + " Light " + (i + 1) + ": " + onOff(corridor.getLight().isOn())
            + " AC: " + onOff(corridor.getAc().isOn()));
      }

      List<SubCorridor> subCorridors = floor.getSubCorridors();
      for (int i = 0; i < subCorridors.size(); i++) {
        SubCorridor corridor = subCorridors.get(i);
        System.out.println("Sub corridor " + (i + 1)
            + " Light " + (i + 1) + ": " + onOff(corridor.getLight().isOn())
            + " AC: " + onOff(corridor.getAc().isOn()));
      }

      System.out.println();
    }
  }

  private String onOff(boolean on) {
    return on ? "ON" : "OFF";
  }

}
