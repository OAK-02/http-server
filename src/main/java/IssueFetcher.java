import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

// import com.fasterxml.jackson.databind.ObjectMapper;

public class IssueFetcher {

    public static HttpResponse<byte[]> getIssueData() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.boot.dev/v1/courses_rest_api/learn-http/issues"))
                .GET()
                .build();

        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

        return response;
    }

    public static class Issue {
        public int estimate;
        public String id;
        public String title;
        public String status;

        @Override
        public String toString() {
            return "Issue [estimate=" + estimate + ", id=" + id + ", title=" + title + ", status=" + status + "]";
        }
    }

    public static class ParseURL {
        public String protocol;
        public String username;
        public String password;
        public String hostname;
        public String port;
        public String pathname;
        public String search;
        public String hash;

        @Override
        public String toString() {
            return "ParseURL [protocol=" + protocol + ", username=" + username + ", password=" + password
                    + ", hostname=" + hostname + ", port=" + port + ", pathname=" + pathname + ", search=" + search
                    + ", hash=" + hash + "]";
        }
    }

    public static void main(String[] args) {
        try {
            HttpResponse<byte[]> data = getIssueData();
            String dataString = new String(data.body());
            // JSON Decoder
            ObjectMapper mapper = new ObjectMapper();

            // jackson json with single JSON object
            // Issue issue = mapper.readValue(new File("testing.json"), Issue.class);
            // System.out.println(issue.estimate);
            // System.out.println(issue.id);
            // System.out.println(issue.title);
            // System.out.println(issue.status);
            // jackson json with single JSON List
            // List<Issue> issues = mapper.readValue(dataString, new
            // TypeReference<List<Issue>>() {
            // });
            // System.out.println(issues.get(0).toString());
            // Issue issue = new Issue();
            // issue.estimate = 1;
            // issue.id = "1";
            // issue.title = "Issue 1";
            // issue.status = "TODO";
            // System.out.println(issue);
            // String jsonIssue = mapper.writeValueAsString(issue);
            // System.out.println(jsonIssue);

            // // dealing with serialized json of unexected types
            // Map<String, Object> jsonMap = mapper.readValue(new File("testing.json"), new
            // TypeReference<Map<String, Object>>() {});
            // System.out.println(jsonMap.get("name").getClass());
            // System.out.println(jsonMap.get("age").getClass());
            // System.out.println(jsonMap.get("skills").getClass());
            // @SuppressWarnings("unchecked")
            // Map<String, Object> metaObj = (Map<String, Object>) jsonMap.get("meta");
            // System.out.println(metaObj.get("active").getClass());
            // System.out.println(metaObj.get("score").getClass());

            // DNS
            // String domain = "boot.dev";
            // HttpRequest request = HttpRequest.newBuilder()
            // .uri(URI.create(String.format("https://dns.google/resolve?name=%s&type=A",
            // domain)))
            // .GET()
            // .build();
            // HttpClient client = HttpClient.newHttpClient();
            // HttpResponse<byte[]> response = client.send(request,
            // HttpResponse.BodyHandlers.ofByteArray());
            // String responseBody = new String(response.body());
            // System.out.println(responseBody);
            // Map<String, Object> map = mapper.readValue(responseBody, new
            // TypeReference<Map<String, Object>>() {});
            // List<Map<String, Object>> answer = (List<Map<String, Object>>)
            // map.get("Answer");
            // for (Map<String, Object> record : answer) {
            // System.out.println(record.get("data"));
            // }
            // URL url = new URL("https://dns.google/resolve?name=boot.dev&type=A");
            // System.out.println(url.getAuthority());
            // System.out.println(url.getProtocol());

            URL url = new URL("http://testuser:testpass@testdomain.com:8080/testpath?testsearch=testvalue#testhash");
            ParseURL parsedURL = new ParseURL();
            parsedURL.protocol = url.getProtocol();
            String[] userInfo = url.getUserInfo().split(":");
            parsedURL.username = userInfo[0];
            parsedURL.password = userInfo[1];
            parsedURL.hostname = url.getHost();
            parsedURL.port = Integer.toString(url.getPort());
            parsedURL.pathname = url.getPath();
            parsedURL.search = url.getQuery();
            parsedURL.hash = url.getRef();
            System.out.println(parsedURL);
        } catch (IOException | InterruptedException e) {
            System.err.println("Error creating request: " + e.getMessage());
        }
    }
}
