// Displays current temperature and humidity.
public class CurrentConditionsDisplay implements Observer {
    @Override
    public void update(float temperature, float humidity, float pressure) {
        // Pressure is ignored by this display.
        System.out.println("[Current] Temp: " + temperature + "C, Humidity: " + humidity + "%");
    }
}