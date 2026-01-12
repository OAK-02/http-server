import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

public class JsonTesting {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("Full Name", "John Doe");
        System.out.println(jsonObj);

        String jsonString = "{\"Full Name\":\"Ritu Sharma\",\"Tuition Fees\":65400.0,\"Roll No.\":1704310046}";
        Object obj = JSONValue.parse(jsonString);
        JSONObject j2 = (JSONObject) obj;
        System.out.println(j2.get("Tuition Fees"));
    }
}
