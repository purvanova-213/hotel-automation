import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import controller.MainController;
import models.Floor;
import models.Hotel;
import models.HotelBuilder;
import models.SubCorridor;


class HotelAutomationTest {

  private final MainController controller = new MainController();

  private Hotel newHotel() {
    return HotelBuilder.hotel(2, 1, 2);
  }

  @Test
  void defaultState_bothSubAcsOn_noSubLightsOn() {
    Hotel hotel = newHotel();
    controller.control(hotel);

    for (Floor floor : hotel.getFloors()) {
      assertTrue(floor.getMainCorridors().get(0).getLight().isOn(), "main light on");
      assertTrue(floor.getMainCorridors().get(0).getAc().isOn(), "main ac on");
      for (SubCorridor sub : floor.getSubCorridors()) {
        assertFalse(sub.getLight().isOn(), "sub light off by default");
        assertTrue(sub.getAc().isOn(), "sub ac on by default");
      }
    }
  }

  @Test
  void motionInFloor1Sub2_shedsFloor1Sub1Ac_lightsSub2() {
    Hotel hotel = newHotel();
    controller.control(hotel);

    hotel.applyMotion(1, 2, true);
    controller.control(hotel);

    Floor f1 = hotel.getFloors().get(0);
    SubCorridor f1sub1 = f1.getSubCorridors().get(0);
    SubCorridor f1sub2 = f1.getSubCorridors().get(1);

    assertTrue(f1sub2.getLight().isOn(), "occupied sub 2 light on");
    assertTrue(f1sub2.getAc().isOn(), "occupied sub 2 ac stays on");
    assertFalse(f1sub1.getAc().isOn(), "budget sheds the idle sub 1 ac");
    assertTrue(f1.powerConsumption() <= f1.powerBudget(), "floor 1 within budget");

    Floor f2 = hotel.getFloors().get(1);
    for (SubCorridor sub : f2.getSubCorridors()) {
      assertTrue(sub.getAc().isOn(), "floor 2 unaffected");
      assertFalse(sub.getLight().isOn());
    }
  }

  @Test
  void noMotionInFloor1Sub2_returnsToDefault() {
    Hotel hotel = newHotel();
    controller.control(hotel);
    hotel.applyMotion(1, 2, true);
    controller.control(hotel);

    hotel.applyMotion(1, 2, false);
    controller.control(hotel);

    Floor f1 = hotel.getFloors().get(0);
    SubCorridor f1sub1 = f1.getSubCorridors().get(0);
    SubCorridor f1sub2 = f1.getSubCorridors().get(1);

    assertFalse(f1sub2.getLight().isOn(), "sub 2 light off once vacant");
    assertTrue(f1sub1.getAc().isOn(), "sub 1 ac back on (no motion -> no shedding)");
    assertTrue(f1sub2.getAc().isOn(), "sub 2 ac on");
  }

  @Test
  void budgetRuleRunsLast_soOnRulesNeverOverrideShedding() {

    Hotel hotel = newHotel();
    hotel.applyMotion(1, 2, true);
    controller.control(hotel);

    SubCorridor f1sub1 = hotel.getFloors().get(0).getSubCorridors().get(0);
    assertFalse(f1sub1.getAc().isOn(),
        "shed AC must remain off after a full control cycle (budget runs last)");
  }

  @Test
  void powerBudgetFormula() {
    Floor floor = HotelBuilder.floor(3, 4);
    assertEquals(85, floor.powerBudget());
  }
}
