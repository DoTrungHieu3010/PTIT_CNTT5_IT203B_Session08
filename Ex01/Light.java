package Ex01;

public class Light implements Device {
    @Override
    public void turnOn() {
        System.out.println("Bật đèn");
    }

    @Override
    public void turnOff() {
        System.out.println("Tắt đèn");
    }
}
