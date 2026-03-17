package Ex01;

public class FanFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("Đã tạo quạt");
        return new Fan();
    }
}
