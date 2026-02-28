// Before: WeatherApp is tightly coupled to OpenWeatherMapAPI
class OpenWeatherMapAPI {
    public String fetchWeather(String city) {
        System.out.println("Calling OpenWeatherMap API for: " + city);
        // Simulated API response
        return "Sunny, 25C";
    }
}

class WeatherApp {
    private OpenWeatherMapAPI api;

    public WeatherApp() {
        this.api = new OpenWeatherMapAPI(); // Direct dependency!
    }

    public void displayWeather(String city) {
        String weather = api.fetchWeather(city);
        System.out.println("Weather in " + city + ": " + weather);
    }
}

// Usage
public class OldWeatherServiceMain {
    public static void main(String[] args) {
        WeatherApp app = new WeatherApp();
        app.displayWeather("London");
    }
}

// TODO: Create a WeatherProvider interface with a getWeather(city) method.
// TODO: Make OpenWeatherMapProvider implement the interface.
// TODO: Refactor WeatherApp to accept a WeatherProvider via its constructor.