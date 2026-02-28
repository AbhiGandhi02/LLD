// Before: WeatherApp is tightly coupled to OpenWeatherMapAPI
class OpenWeatherMapAPI implements WeatherProvider{
    @Override
    public String fetchWeather(String city) {
        System.out.println("Calling OpenWeatherMap API for: " + city);
        // Simulated API response
        return "Sunny, 25C";
    }
}

class WeatherStackProvider implements WeatherProvider{
    @Override
    public String fetchWeather(String city) {
        System.out.println("Calling WeatherStack API for: " + city);
        // Simulated API response
        return "Cloudy, 18C";
    }
}

interface WeatherProvider{
    String fetchWeather(String city);
}

class WeatherApp {
    private WeatherProvider api;

    public WeatherApp(WeatherProvider api) {
        this.api = api; // Direct dependency!
    }

    public void displayWeather(String city) {
        String weather = api.fetchWeather(city);
        System.out.println("Weather in " + city + ": " + weather);
    }
}

// Usage
public class NewWeatherServiceSMain {
    public static void main(String[] args) {
        System.out.println("--- OpenWeatherMap ---");
        WeatherApp app = new WeatherApp(new OpenWeatherMapAPI());
        app.displayWeather("London");

        System.out.println();

        System.out.println("--- WeatherStack ---");
        WeatherApp app2 = new WeatherApp(new WeatherStackProvider());
        app2.displayWeather("London");
    }
}

// TODO: Create a WeatherProvider interface with a getWeather(city) method.
// TODO: Make OpenWeatherMapProvider implement the interface.
// TODO: Refactor WeatherApp to accept a WeatherProvider via its constructor.