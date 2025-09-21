package apicall;

import java.net.http.*;
import java.net.URI;
import org.json.JSONArray;
import org.json.JSONObject;

public class GithubAPI {
    public static void main(String[] args) {
        try {
            String username = "octocat";  // change to your GitHub username
            String url = "https://api.github.com/users/" + username + "/repos";

            // Create HttpClient
            HttpClient client = HttpClient.newHttpClient();

            // Build the request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/vnd.github.v3+json")
                    .build();

            // Send request
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Print raw response (optional)
            // System.out.println("API Response: " + response.body());

            // Parse JSON array of repositories
            JSONArray repos = new JSONArray(response.body());

            int totalStars = 0;
            int totalForks = 0;

            for (int i = 0; i < repos.length(); i++) {
                JSONObject repo = repos.getJSONObject(i);
                String name = repo.getString("name");
                int stars = repo.getInt("stargazers_count");
                int forks = repo.getInt("forks_count");

                totalStars += stars;
                totalForks += forks;

                System.out.println("Repo: " + name + " ⭐ " + stars + " 🍴 " + forks);
            }

            System.out.println("\nTotal Stars: " + totalStars);
            System.out.println("Total Forks: " + totalForks);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
