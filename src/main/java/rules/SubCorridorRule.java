package rules;

import models.Floor;
import models.SubCorridor;

public class SubCorridorRule implements Rules{

    //if motion then light on
    @Override
    public void apply(Floor floor) {

        for(SubCorridor subCorridor : floor.getSubCorridors()) {
            if(subCorridor.isOccupied()) {
                subCorridor.turnLightOn();
            }
            else {
                subCorridor.turnLightOff();
                subCorridor.turnAcOn();
            }
        }
        
    }

}
