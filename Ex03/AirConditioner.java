package Ex03;

public class AirConditioner {
    private int temperature = 27;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Nhiệt độ = " + temp);
    }

    public int getTemperature() {
        return temperature;
    }
}
