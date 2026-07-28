import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import models.Floor;
import models.HotelBuilder;
import models.SubCorridor;
import rules.AcRule;
import rules.BudgetRule;
import rules.MainCorridorRule;

class BudgetRuleTest {

  @Test
  void shedsOneUnoccupiedSubAcWhenFloorIsOccupiedAndOverBudget() {
    Floor floor = HotelBuilder.floor(1, 2);
    SubCorridor occupied = floor.getSubCorridors().get(1);
    SubCorridor idle = floor.getSubCorridors().get(0);
    occupied.markMotion();

    new MainCorridorRule().apply(floor);
    new AcRule().apply(floor);
    new BudgetRule().apply(floor);

    assertTrue(floor.powerConsumption() <= floor.powerBudget(),
        "floor should be within budget after budget rule");
    assertFalse(idle.getAc().isOn(), "the unoccupied sub AC should be shed");
    assertTrue(occupied.getAc().isOn(), "an occupied sub AC must never be shed");
  }

  @Test
  void doesNothingWhenFloorHasNoMotion_reactiveAssumption() {
    Floor floor = HotelBuilder.floor(1, 2);

    new MainCorridorRule().apply(floor);
    new AcRule().apply(floor);
    new BudgetRule().apply(floor);       

    for (SubCorridor sub : floor.getSubCorridors()) {
      assertTrue(sub.getAc().isOn(),
          "with no motion, no sub AC should be shed even if over budget");
    }
  }

  @Test
  void neverShedsAnOccupiedSubAc() {
    Floor floor = HotelBuilder.floor(1, 2);
    floor.getSubCorridors().forEach(SubCorridor::markMotion);

    new MainCorridorRule().apply(floor);
    new AcRule().apply(floor);
    new BudgetRule().apply(floor);

    for (SubCorridor sub : floor.getSubCorridors()) {
      assertTrue(sub.getAc().isOn(), "occupied sub ACs must stay on");
    }
  }
}
