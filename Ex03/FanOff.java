package Ex03;

public class FanOff implements Command {
    private Fan fan;

    public FanOff(Fan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.off();
    }

    public void undo() {
        fan.on();
    }
}
