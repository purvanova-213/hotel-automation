package models;

public abstract class Corridor {

  private Equipment light;
  private Equipment ac;

  public Corridor(Equipment light, Equipment ac) {
    this.light = light;
    this.ac = ac;
  }

  public void turnLightOn()  { light.turnOn(); }
  public void turnLightOff() { light.turnOff(); }

  public void turnAcOn()  { ac.turnOn(); }
  public void turnAcOff() { ac.turnOff(); }

  public Equipment getLight() { return light; }
  public Equipment getAc()    { return ac; }

  public int powerConsumption() {
    return light.powerConsumption() + ac.powerConsumption();
  }

}
