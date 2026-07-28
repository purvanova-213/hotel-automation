import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import controller.MainController;
import models.Floor;
import models.Hotel;
import models.HotelBuilder;
import rules.Rules;

/**
 * Verifies the controller depends only on the Rules abstraction: we inject a
 * fake rule and confirm the controller applies it to every floor, in order.
 */
class MainControllerTest {

  @Test
  void appliesInjectedRuleToEveryFloor() {
    // a fake rule that just counts how many floors it was applied to
    class CountingRule implements Rules {
      int applied = 0;
      public void apply(Floor floor) { applied++; }
    }
    CountingRule fake = new CountingRule();

    Hotel hotel = HotelBuilder.hotel(3, 1, 2); // 3 floors
    new MainController(List.of(fake)).control(hotel);

    assertEquals(3, fake.applied, "rule should be applied once per floor");
  }

  @Test
  void appliesRulesInListOrder() {
    StringBuilder order = new StringBuilder();
    Rules first = floor -> order.append("A");
    Rules second = floor -> order.append("B");

    Hotel hotel = HotelBuilder.hotel(1, 1, 1);
    new MainController(List.of(first, second)).control(hotel);

    assertEquals("AB", order.toString(), "rules run in the order supplied");
  }

  @Test
  void defaultConstructorProducesWorkingController() {
    // the no-arg constructor should wire the standard rules and run cleanly
    Hotel hotel = HotelBuilder.hotel(1, 1, 2);
    new MainController().control(hotel);

    assertTrue(hotel.getFloors().get(0).getMainCorridors().get(0).getLight().isOn(),
        "standard rules should turn the main corridor light on");
  }
}
