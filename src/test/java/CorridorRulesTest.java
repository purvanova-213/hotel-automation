import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import models.Floor;
import models.HotelBuilder;
import models.MainCorridor;
import models.SubCorridor;
import rules.AcRule;
import rules.MainCorridorRule;
import rules.SubCorridorRule;

class CorridorRulesTest {

  @Test
  void mainCorridorLightsAreAlwaysOn() {
    Floor floor = HotelBuilder.floor(1, 2);

    new MainCorridorRule().apply(floor);

    for (MainCorridor main : floor.getMainCorridors()) {
      assertTrue(main.getLight().isOn(), "main corridor light should be on at night");
    }
  }

  @Test
  void allAcsDefaultOn() {
    Floor floor = HotelBuilder.floor(1, 2);

    new AcRule().apply(floor);

    for (MainCorridor main : floor.getMainCorridors()) {
      assertTrue(main.getAc().isOn());
    }
    for (SubCorridor sub : floor.getSubCorridors()) {
      assertTrue(sub.getAc().isOn());
    }
  }

  @Test
  void subCorridorLightOnWhenOccupied() {
    Floor floor = HotelBuilder.floor(1, 2);
    SubCorridor sub = floor.getSubCorridors().get(0);
    sub.markMotion();

    new SubCorridorRule().apply(floor);

    assertTrue(sub.getLight().isOn(), "occupied sub corridor light should be on");
  }

  @Test
  void subCorridorLightOffWhenVacant() {
    Floor floor = HotelBuilder.floor(1, 2);
    SubCorridor sub = floor.getSubCorridors().get(0);
    sub.markMotion();
    new SubCorridorRule().apply(floor);

    sub.markVacant();
    new SubCorridorRule().apply(floor);

    assertFalse(sub.getLight().isOn(), "vacant sub corridor light should be off");
  }
}
