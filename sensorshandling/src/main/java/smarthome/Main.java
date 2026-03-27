package smarthome;

import smarthome.mediator.ConcreteMediator;
import smarthome.sensors.LightSensor;
import smarthome.sensors.RainSensor;
import smarthome.sensors.TempSensor;

public class Main {
    public static void main(String[] args) {
        ConcreteMediator cMediator = new ConcreteMediator();

        cMediator.setRainSensor(new RainSensor());
        RainSensor rain = cMediator.getRainSensor();
        rain.setStatus(true);
        cMediator.mediate(rain);

        cMediator.setLightSensor(new LightSensor());
        LightSensor light = cMediator.getLightSensor();
        light.setStatus(true);
        cMediator.mediate(light);

        cMediator.setTempSensor(new TempSensor());
        TempSensor temp = cMediator.getTempSensor();
        temp.setStatus(true);
        cMediator.mediate(temp);
        
    }
}