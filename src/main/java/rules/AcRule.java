package rules;

import java.util.List;

import models.Floor;
import models.MainCorridor;
import models.SubCorridor;

public class AcRule implements Rules{

    //ac always on in sub corridors
    @Override
    public void apply(Floor floor) {
        List<MainCorridor> mainCorridors = floor.getMainCorridors();
        List<SubCorridor> subCorridors = floor.getSubCorridors();

        mainCorridors.forEach(MainCorridor::turnAcOn);
        subCorridors.forEach(SubCorridor::turnAcOn);
        
    }

}
