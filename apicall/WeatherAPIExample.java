package apicall;

import java.net.http.*;
import java.net.URI;
import org.json.JSONObject;

public class WeatherAPIExample {
    public static void main(String[] args) {
        try {
            // Example: get details of a GitHub user
            String username = "octocat";  // try replacing with your username
            String url = "https://api.github.com/users/" + username;

            // Create HttpClient
            HttpClient client = HttpClient.newHttpClient();

            // Build the request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/vnd.github.v3+json")
                    .build();

            // Send request
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Print raw response
            System.out.println("API Response: " + response.body());

            // Parse JSON
            JSONObject json = new JSONObject(response.body());

            // Extract some fields
            String login = json.getString("login");
            int id = json.getInt("id");
            int publicRepos = json.getInt("public_repos");

            System.out.println("Login: " + login);
            System.out.println("ID: " + id);
            System.out.println("Public Repos: " + publicRepos);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
