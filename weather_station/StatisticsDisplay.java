// Tracks and displays min/max temperature.
public class StatisticsDisplay implements Observer {
    private float maxTemp = Float.NEGATIVE_INFINITY;
    private float minTemp = Float.POSITIVE_INFINITY;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        maxTemp = Math.max(maxTemp, temperature);
        minTemp = Math.min(minTemp, temperature);
        System.out.println("[Statistics] Max: " + maxTemp + "C, Min: " + minTemp + "C");
    }
}