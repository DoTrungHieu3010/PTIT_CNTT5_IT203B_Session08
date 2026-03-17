package Ex03;

public class SetTemperature implements Command {
    private AirConditioner ac;
    private int newTemp;
    private int prevTemp;

    public SetTemperature(AirConditioner ac, int temp) {
        this.ac = ac;
        this.newTemp = temp;
    }

    public void execute() {
        prevTemp = ac.getTemperature();
        ac.setTemperature(newTemp);
    }

    public void undo() {
        ac.setTemperature(prevTemp);
    }
}
