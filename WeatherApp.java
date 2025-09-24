import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class WeatherService {
    private static final String API_KEY = "0f9676ddf591dda389074775edc122a6";

    public String getWeather(String city) throws Exception {
        String urlString = "http://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + API_KEY + "&units=metric";

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        // Parse JSON
        JSONObject obj = new JSONObject(response.toString());
        JSONObject main = obj.getJSONObject("main");
        double temp = main.getDouble("temp");
        int humidity = main.getInt("humidity");
        String description = obj.getJSONArray("weather")
                .getJSONObject(0)
                .getString("description");

        return "Weather in " + city + ":\n" +
                "Temperature: " + temp + " °C\n" +
                "Condition: " + description + "\n" +
                "Humidity: " + humidity + "%\n";
    }
}
