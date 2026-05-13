import java.util.HashMap;
import java.util.Scanner;

class Weather {
    String condition;
    int temperature;
    int humidity;

    Weather(String condition, int temperature, int humidity) {
        this.condition = condition;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    void displayWeather(String city) {
        System.out.println("\nWeather Report for " + city);
        System.out.println("Condition: " + condition);
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Humidity: " + humidity + "%");
    }
}

public class WeatherApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Weather> weatherData = new HashMap<>();

        weatherData.put("Delhi", new Weather("Sunny", 38, 40));
        weatherData.put("Mumbai", new Weather("Humid", 32, 75));
        weatherData.put("Chennai", new Weather("Cloudy", 34, 68));
        weatherData.put("Bangalore", new Weather("Rainy", 28, 80));
        weatherData.put("Kolkata", new Weather("Thunderstorms", 31, 85));

        int choice;

        do {
            System.out.println("\n===== WEATHER APP MENU =====");
            System.out.println("1. Search Weather by City");
            System.out.println("2. View Available Cities");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter city name: ");
                    String city = sc.nextLine();

                    if (weatherData.containsKey(city)) {
                        weatherData.get(city).displayWeather(city);
                    } else {
                        System.out.println("City not found in database.");
                    }
                    break;

                case 2:
                    System.out.println("\nAvailable Cities:");
                    for (String availableCity : weatherData.keySet()) {
                        System.out.println("- " + availableCity);
                    }
                    break;

                case 3:
                    System.out.println("Exiting Weather App...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}
