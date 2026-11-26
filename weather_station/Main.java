public class Main {
    public static void main(String[] args) {
        // Subject
        WeatherData weatherData = new WeatherData();

        // Observers
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay();
        StatisticsDisplay statsDisplay = new StatisticsDisplay();
        ForecastDisplay forecastDisplay = new ForecastDisplay();

        // Register observers with subject
        weatherData.registerObserver(currentDisplay);
        weatherData.registerObserver(statsDisplay);
        weatherData.registerObserver(forecastDisplay);

        // Simulate changing weather data
        weatherData.setMeasurements(25.0f, 66.0f, 1013.0f);
        weatherData.setMeasurements(22.0f, 70.0f, 1100.0f);
        weatherData.setMeasurements(28.0f, 60.0f, 1010.0f);

        // Remove one observer and test again
        System.out.println("\n-- Removing ForecastDisplay --");
        weatherData.removeObserver(forecastDisplay);
        weatherData.setMeasurements(20.0f, 55.0f, 1018.0f);
    }
}