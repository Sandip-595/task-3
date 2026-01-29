import java.io.*;
import java.net.*;

/**
 * ClientHandler
 * Handles one client connection
 */
public class ClientHandler implements Runnable {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String username; // Stores client name

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(
                    socket.getOutputStream(), true);

            // Ask client for username
            out.println("Enter your name:");
            username = in.readLine();

            // Notify all users that a new user joined
            ChatServer.broadcast(
                    "*** " + username + " has joined the chat ***", this);

            String message;

            // Read messages from client
            while ((message = in.readLine()) != null) {

                // Prefix message with username
                String formattedMessage =
                        "[" + username + "]: " + message;

                ChatServer.broadcast(formattedMessage, this);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {}

            // Notify users that client left
            ChatServer.broadcast(
                    "*** " + username + " has left the chat ***", this);

            ChatServer.removeClient(this);
        }
    }

    void sendMessage(String message) {
        out.println(message);
    }
}
