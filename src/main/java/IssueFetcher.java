import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

import com.fasterxml.jackson.databind.ObjectMapper;

public class IssueFetcher {

    public static HttpResponse<byte[]> getIssueData() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.boot.dev/v1/courses_rest_api/learn-http/issues"))
                .GET()
                .build();

        HttpResponse<byte[]> response =
                client.send(request, HttpResponse.BodyHandlers.ofByteArray());

        return response;
    }

    public static class InnerIssueFetcher {
        private String name;
        private String age;
        public InnerIssueFetcher(String name, String age) {
            this.name = name;
            this.age = age;
        }
        public String getName() {
            return name;
        }
        public String getAge() {
            return age;
        }
        public void setName(String name) {
            this.name = name;
        }
        public void setAge(String age) {
            this.age = age;
        }
    }

    public static void main(String[] args) {
        try {
            HttpResponse<byte[]> data = getIssueData();
            String dataString = new String(data.body());
            IssueFetcher.InnerIssueFetcher obj = new InnerIssueFetcher("Omar", "22");
            ObjectMapper mapper = new ObjectMapper();
            // File file = new File("target/inner.json");
            // byte[] fileData = Files.readAllBytes(Path.of("target/inner.json"));
            // System.out.println(new String(fileData));
            // Object obj = mapper.readValue(dataString, Object.class);
            // System.out.println(
            //     mapper.writerWithDefaultPrettyPrinter()
            //         .writeValueAsString(obj)
            // );
        } catch (IOException | InterruptedException e) {
            System.err.println("Error creating request: " + e.getMessage());
        }
    }
}
