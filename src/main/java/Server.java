public class Server {
    public static String DEFAULT_PORT_NUMBER = "8000";
    private String port_number;

    public Server(String port_number) {
        this.port_number = port_number;
    }

    public Server() {
        this.port_number = DEFAULT_PORT_NUMBER;
    }

    private void start_recieveing_requests() {
        // String url = "localhost"
    } 

    private String handle_request(String request) {
        return "200";
    }
}