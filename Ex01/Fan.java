package Ex01;

public class Fan implements Device {
    @Override
    public void turnOn() {
        System.out.println("Bật quạt");
    }

    @Override
    public void turnOff() {
        System.out.println("Tắt quạt");
    }
}