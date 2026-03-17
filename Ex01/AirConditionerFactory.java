package Ex01;

public class AirConditionerFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("Đã tạo điều hòa");
        return new AirConditioner();
    }
}
