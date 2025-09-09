import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
           
            String urlString = "https://student-info-api.netlify.app/.netlify/functions/submit_student_info";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "application/json");
            conn.setDoOutput(true);


            String jsonInputString = """
            {
                "UCID": "lvd",
                "first_name": "Luis",
                "last_name": "Duarte",
                "github_username": "LUIS-vDUARTE",
                "discord_username": "Lil'Luis403",
                "favorite_cartoon": "Regular Show",
                "favorite_language": "Java",
                "movie_or_game_or_book": "MineCraft",
                "section": "101"
            }
            """;

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int status = conn.getResponseCode();
            System.out.println("Status: " + status);

            try (Scanner scanner = new Scanner(
                    (status < 400) ? conn.getInputStream() : conn.getErrorStream(),
                    StandardCharsets.UTF_8)) {
                scanner.useDelimiter("\\A");
                String response = scanner.hasNext() ? scanner.next() : "";
                System.out.println("Response: " + response);
            }
            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}