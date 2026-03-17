package Ex01;

public class LightFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("Đã tạo đèn");
        return new Light();
    }
}