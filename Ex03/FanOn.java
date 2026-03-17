package Ex03;

public class FanOn implements Command {
    private Fan fan;

    public FanOn(Fan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.on();
    }

    public void undo() {
        fan.off();
    }
}
