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
import java.util.Random;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

// import com.fasterxml.jackson.databind.ObjectMapper;

public class IssueFetcher {
    private static HttpClient client = HttpClient.newHttpClient();
    private static ObjectMapper mapper = new ObjectMapper();
    private static Random random = new Random(0);
    private static String CHARACTERS = "ABCDEF0123456789";

    public static HttpResponse<byte[]> getIssueData() throws IOException, InterruptedException {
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

    // Project POJO
    public static class Project {
        public String id;
        public String title;
        public boolean completed;
        public int assignees;

        // public Project(String id, String title, boolean completed, int assignees) {
        //     this.id = id;
        //     this.title = title;
        //     this.completed = completed;
        //     this.assignees = assignees;
        // }

        @Override
        public String toString() {
            return "Project [id=" + id + ", title=" + title + ", completed=" + completed + ", assignees=" + assignees
                    + "]";
        }
    }

    public static class User {
        public String Role;
        public String ID;
        public int Experience;
        public boolean Remote;
        public static class UserInfo {
            public String Name;
            public String Location;
            public int Age;
            public UserInfo(String Name, String Location, int Age) {
                this.Name = Name;
                this.Location = Location;
                this.Age = Age;
            }
        }
        public UserInfo User;
        public User(String Role, String ID, int Experience, boolean Remote, UserInfo User) {
            this.Role = Role;
            this.ID = ID;
            this.Experience = Experience;
            this.Remote = Remote;
            this.User = User;
        }
        // public String email;
        // public String id;
        // public Address address;
        // public String phone;
        // public String website;
        // public Company company;
        // public class Company {
        //     public String name;
        //     public String catchPhrase;
        //     public String bs;

        //     @Override
        //     public String toString() {
        //         return "Company [name=" + name + ", catchPhrase=" + catchPhrase + ", bs=" + bs + "]";
        //     }
        // }
        // public class Address {
        //     public String street;
        //     public String suite;
        //     public String city;
        //     public String zipcode;
        //     public Geo geo;
        //     public class Geo {
        //         public String lat;
        //         public String lng;
        //         @Override
        //         public String toString() {
        //             return "Geo [lat=" + lat + ", lng=" + lng + "]";
        //         }
        //     }
        //     @Override
        //     public String toString() {
        //         return "Address [street=" + street + ", suite=" + suite + ", city=" + city + ", zipcode=" + zipcode
        //                 + ", geo=" + geo + "]";
        //     }
        // }
        // public String toPrettyString() {
        //     try {
        //         return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(this);
        //     } catch (Exception e) {
        //         return toString();
        //     }
        // }
        // @Override
        // public String toString() {
        //     return "User [name=" + name + ", username=" + username + ", email=" + email + ", id=" + id + ", address="
        //             + address + ", phone=" + phone + ", website=" + website + ", company=" + company + "]";
        // }
    }

    public static Project getProjects(String apiKey, String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .header("X-API-Key", apiKey)
                .header("Content-Type", "application/json")
                .build();
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Project proj = mapper.readValue(response.body(), Project.class);
        return proj;
    }

    public static void putProject(String apiKey, String url, Project proj) throws Exception {
        String jsonProj = mapper.writeValueAsString(proj);
        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .PUT(HttpRequest.BodyPublishers.ofString(jsonProj))
        .header("X-API-Key", apiKey)
        .header("Content-Type", "application/json")
        .build();
        client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Project updated");
    }

    public static String generateKey() {
        StringBuilder key = new StringBuilder();
        int characters_length = CHARACTERS.length();
        for (int i = 0; i < characters_length; i++)
            key.append(CHARACTERS.charAt(random.nextInt(characters_length)));
        return key.toString();
    }

    public static class Comment {
        public String id;
        public String userId;
        public String comment;

        @Override
        public String toString() {
            return "Comment [id=" + id + ", userId=" + userId + ", comment=" + comment + "]";
        }        
    }
    
    public static void updateUser(String url, String apiKey, User user, String id) {
        try {
            String jsonUser = mapper.writeValueAsString(user);
            HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url + "/" + id))
                .PUT(HttpRequest.BodyPublishers.ofString(jsonUser))
                .header("X-API-Key", apiKey)
                .header("Content-Type", "application/json")
                .build();
            client.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.println("User updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String updateUser(String url, String id, String apiKey, User data) throws Exception {
        URI uri = URI.create(url + "/" + id);
        String jsonUser = mapper.writeValueAsString(data);
        HttpRequest req = HttpRequest.newBuilder()
        .uri(uri)
        .header("X-API-Key", apiKey)
        .header("Content-Type", "application/json")
        .PUT(HttpRequest.BodyPublishers.ofString(jsonUser))
        .build();
        HttpClient cli = HttpClient.newHttpClient();
        HttpResponse<String> response = cli.send(req, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public static String getUser(String url, String id, String apiKey) throws Exception {
        URI uri = URI.create(url + "/" + id);
        HttpRequest req = HttpRequest.newBuilder()
        .uri(uri)
        .header("X-API-Key", apiKey)
        .header("Content-Type", "application/json")
        .GET()
        .build();
        HttpClient cli = HttpClient.newHttpClient();
        HttpResponse<String> response = cli.send(req, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }


    public static HttpResponse<String> deleteUser(String url, String id, String apiKey) throws Exception {
        URI uri = URI.create(url + "/" + id);
        HttpRequest req = HttpRequest.newBuilder()
        .uri(uri)
        .header("X-API-Key", apiKey)
        .DELETE()
        .build();
        HttpClient cli = HttpClient.newHttpClient();
        HttpResponse<String> response = cli.send(req, HttpResponse.BodyHandlers.ofString());
        return response;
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

            // URL url = new
            // URL("http://testuser:testpass@testdomain.com:8080/testpath?testsearch=testvalue#testhash");
            // ParseURL parsedURL = new ParseURL();
            // parsedURL.protocol = url.getProtocol();
            // String[] userInfo = url.getUserInfo().split(":");
            // parsedURL.username = userInfo[0];
            // parsedURL.password = userInfo[1];
            // parsedURL.hostname = url.getHost();
            // parsedURL.port = Integer.toString(url.getPort());
            // parsedURL.pathname = url.getPath();
            // parsedURL.search = url.getQuery();
            // parsedURL.hash = url.getRef();
            // System.out.println(parsedURL);

            // HEADERS
            // HttpClient client = HttpClient.newHttpClient();
            // HttpRequest request = HttpRequest.newBuilder()
            //         .uri(URI.create("https://dns.google/resolve?name=boot.dev&type=A"))
            //         .GET()
            //         .build();
            // HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
            // Map<String, List<String>> headers = response.headers().map();
            // System.out.println(headers.get("Content-Type"));

            // String url = "https://api.boot.dev/v1/courses_rest_api/learn-http/projects/52fdfc07-2182-454f-963f-5f0f9a621d72";
            // String apiKey = generateKey();
            // try {
            //     Project proj = getProjects(apiKey, url);
            //     System.out.println("Old Project: " + proj);
            //     Project proj2 = new Project();
            //     proj2.id = "52fdfc07-2182-454f-963f-5f0f9a621d72";
            //     proj2.title = "Project 2";
            //     proj2.completed = false;
            //     proj2.assignees = 1;
            //     putProject(apiKey, url, proj2);
            //     System.out.println("Old Project updated as: " + proj2);
            //     System.out.println("Trying to get updated project with a different apiKey");
            //     Project proj3 = getProjects(apiKey, url);
            //     System.out.println("Updated Project with new key: " + proj3);
            // } catch (Exception e) {
            //     System.err.println("Error creating request: " + e.getMessage());
            // }

            // HttpRequest req  = HttpRequest.newBuilder()
            // .uri(URI.create("https://api.boot.dev/v1/courses_rest_api/learn-http/projects/52fdfc07-2182-454f-963f-5f0f9a621d72"))
            // .GET()
            // .build();
            // HttpClient client = HttpClient.newHttpClient();
            // HttpResponse<byte[]> resp = client.send(req, HttpResponse.BodyHandlers.ofByteArray());
            // String dataS = new String(resp.body());
            // System.out.println("Data String - " + dataS);

            // HttpRequest req = HttpRequest.newBuilder()
            //     .uri(URI.create("https://jsonplaceholder.typicode.com/users"))
            //     // .POST(HttpRequest.BodyPublishers.ofString(apiKey))
            //     // .header("X-API-Key", apiKey)
            //     // .header("Content-Type", "application/json")
            //     .build();
            // HttpClient client = HttpClient.newHttpClient();
            // HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
            // List<User> users = mapper.readValue(resp.body(), new TypeReference<List<User>>() {});
            // for (User u : users) {
            //     System.out.println(u.toPrettyString());
            // }

            // // 1 Create a request
            // String apiKey = generateKey();
            // Comment comment = new Comment();
            // comment.id = "1";
            // comment.userId = "22";
            // comment.comment = "making some useless comments";
            // String jsonComment = mapper.writeValueAsString(comment);
            // HttpRequest req = HttpRequest.newBuilder()
            //     .uri(URI.create("https://api.boot.dev/v1/courses_rest_api/learn-http/users"))
            //     .POST(HttpRequest.BodyPublishers.ofString(jsonComment))
            //     .header("X-API-Key", apiKey)
            //     .header("Content-Type", "application/json")
            //     .build();
            // // 2 Create a client and send request with that client
            // HttpClient client = HttpClient.newHttpClient();
            // HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
            // User responseUser = mapper.readValue(resp.body(), new TypeReference<User>() {});
            // System.out.println(responseUser.toPrettyString());
            // System.out.println(resp.statusCode());
            // System.out.println(resp.body());
            // // 
            // String baseURL = "https://api.boot.dev/v1/courses_rest_api/learn-http/users";
            // String userId = "2f8282cb-e2f9-496f-b144-c0aa4ced56db";
            // apiKey = generateKey();
            // req = HttpRequest.newBuilder()
            //     .uri(URI.create(baseURL + "/" + userId))
            //     .GET()
            //     .header("X-API-Key", apiKey)
            //     .header("Content-Type", "application/json")
            //     .build();
            // resp = client.send(req, HttpResponse.BodyHandlers.ofString());
            // User us = mapper.readValue(resp.body(), new TypeReference<User>() {});
            // System.out.println(resp.body());

            // // Update user
            String apiKey = generateKey();
            // System.out.println(String.format("Api Key :{%s}", apiKey));
            // User.UserInfo userInfo = new User.UserInfo("Omar", "Sydney", 22);
            // User user = new User("Admin", "2f8282cb-e2f9-496f-b144-c0aa4ced56db", 2, true, userInfo);
            // try {
            //     // String updatedUser = updateUser("https://api.boot.dev/v1/courses_rest_api/learn-http/users", "2f8282cb-e2f9-496f-b144-c0aa4ced56db", apiKey, user);
            //     // System.out.println(updatedUser);
            //     // String response = getUser("https://api.boot.dev/v1/courses_rest_api/learn-http/users", "2f8282cb-e2f9-496f-b144-c0aa4ced56db", apiKey);
            //     // System.out.println(response);
            // } catch (Exception e) {
            //     System.err.println("Error getting user: " + e.getMessage());
            // }
            // Delete user
            HttpResponse<String> response = deleteUser("https://api.boot.dev/v1/courses_rest_api/learn-http/users", "2f8282cb-e2f9-496f-b144-c0aa4ced56db", apiKey);
            System.out.println("Response body: " + response.body());
        } catch (Exception e) {
            System.err.println("Error creating request: " + e.getMessage());
        }
    }
}
