package Ex03;

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        Remote remote = new Remote(5);

        remote.setCommand(0, new LightOn(light));
        remote.setCommand(1, new LightOff(light));
        remote.setCommand(2, new SetTemperature(ac, 26));

        remote.pressButton(0);
        remote.pressButton(1);
        remote.undo();
        remote.pressButton(2);
        remote.undo();
    }
}
