import io.github.cdimascio.dotenv.Dotenv;
import tcp.SocketServer;

public class Main {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        int port = Integer.parseInt(dotenv.get("PORT", "8080"));

        SocketServer server = new SocketServer();
        server.start(port);
    }
}
