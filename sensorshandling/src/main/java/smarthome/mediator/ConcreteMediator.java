package smarthome.mediator;

import smarthome.housecomponents.AirCooler;
import smarthome.housecomponents.Awning;
import smarthome.housecomponents.Curtains;
import smarthome.sensors.LightSensor;
import smarthome.sensors.RainSensor;
import smarthome.sensors.Sensors;
import smarthome.sensors.TempSensor;

public class ConcreteMediator implements Mediator {
          private RainSensor rainSensor;
          private LightSensor lightSensor;
          private TempSensor tempSensor;

          private Awning awning;
          private Curtains curtains;
          private AirCooler airCooler;

          public ConcreteMediator() {
                    this.awning = new Awning();
                    this.curtains = new Curtains();
                    this.airCooler = new AirCooler();
          }

          @Override
          public void mediate(Sensors s) {
                    if (s instanceof RainSensor & s.isStatus() == true) {
                              awning.performAwning();
                    }
                    if (s instanceof LightSensor & s.isStatus() == true) {
                              curtains.performCurtains();
                    }
                    if (s instanceof TempSensor & s.isStatus() == true) {
                              airCooler.performAirCooler();
                    }
          }

          public RainSensor getRainSensor() {
                    return rainSensor;
          }

          public void setRainSensor(RainSensor rainSensor) {
                    this.rainSensor = rainSensor;
          }

          public LightSensor getLightSensor() {
                    return lightSensor;
          }

          public void setLightSensor(LightSensor lightSensor) {
                    this.lightSensor = lightSensor;
          }

          public TempSensor getTempSensor() {
                    return tempSensor;
          }

          public void setTempSensor(TempSensor tempSensor) {
                    this.tempSensor = tempSensor;
          }
}
