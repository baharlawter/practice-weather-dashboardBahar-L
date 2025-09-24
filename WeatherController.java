import java.util.Scanner;

public class WeatherController {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        WeatherService weatherService = new WeatherService();

        while (true) {
            System.out.print("Enter city name (or type 'exit' to quit): ");
            String city = scanner.nextLine();
            if (city.equalsIgnoreCase("exit")) break;

            String report = weatherService.getWeather(city);
            System.out.println(report);
        }
    }
}
