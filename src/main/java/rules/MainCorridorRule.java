package rules;

import java.util.List;

import models.Floor;
import models.MainCorridor;

public class MainCorridorRule implements Rules {

    //light always on in main corridors
    @Override
    public void apply(Floor floor) {
        List<MainCorridor> mainCorridors = floor.getMainCorridors();
        mainCorridors.forEach(MainCorridor::turnLightOn);
        
    }

}
