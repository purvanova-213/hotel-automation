package controller;

import java.util.Arrays;
import java.util.List;

import models.Floor;
import models.Hotel;
import rules.AcRule;
import rules.BudgetRule;
import rules.MainCorridorRule;
import rules.Rules;
import rules.SubCorridorRule;

public class MainController {

  private final List<Rules> rules;

  //BudgetRule must run last because it switches equipment OFF
  public MainController() {
    this(Arrays.asList(
        new MainCorridorRule(),
        new SubCorridorRule(),
        new AcRule(),
        new BudgetRule()));
  }

  public MainController(List<Rules> rules) {
    this.rules = rules;
  }

  public void control(Hotel hotel) {
    for (Floor floor : hotel.getFloors()) {
      for (Rules rule : rules) {
        rule.apply(floor);
      }
    }
  }

}
