package Ex04;

public class Fan implements Observer {

    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Tắt quạt");
        } else if (temperature <= 25) {
            System.out.println("Tốc độ trung bình");
        } else {
            System.out.println("Tốc độ mạnh");
        }
    }
}
