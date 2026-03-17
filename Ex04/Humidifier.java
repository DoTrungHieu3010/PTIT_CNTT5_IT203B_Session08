package Ex04;

public class Humidifier implements Observer {
    @Override
    public void update(int temperature) {
        System.out.println("Điều chỉnh độ ẩm " + temperature);
    }
}
