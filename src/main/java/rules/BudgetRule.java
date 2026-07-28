package rules;

import models.Floor;
import models.SubCorridor;

public class BudgetRule implements Rules{


    @Override
    public void apply(Floor floor) {

        //only shed when floor is occupied, keeps sample's default state
        if (!hasMotion(floor)) {
            return;
        }

        int totalPower = floor.powerConsumption();
        int powerBudget = floor.powerBudget();

        while(totalPower > powerBudget) {

            boolean changed = false;
            
            for(SubCorridor subCorridor : floor.getSubCorridors()) {
                if(!subCorridor.isOccupied() && subCorridor.getAc().isOn()) {
                    subCorridor.turnAcOff();
                    totalPower = floor.powerConsumption();
                    changed = true;
                    break;
                }
            }

            if(!changed) {
                break;
            }
        }

    }

    private boolean hasMotion(Floor floor) {
        for (SubCorridor subCorridor : floor.getSubCorridors()) {
            if (subCorridor.isOccupied()) {
                return true;
            }
        }
        return false;
    }

}
