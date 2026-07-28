package models;

public class Equipment {

  private EquipmentType type;
  private boolean isOn;
  private int powerRating;

  public Equipment(EquipmentType type, int powerRating) {
    this.type = type;
    this.powerRating = powerRating;
  }

  public void turnOn() {
    this.isOn = true;
  }

  public void turnOff() {
    this.isOn = false;
  }

  public boolean isOn() {
    return isOn;
  }

  public EquipmentType getType() {
    return type;
  }

  public int powerConsumption() {
    if(isOn){
      return powerRating;
    }
    else return 0;
  }

}
