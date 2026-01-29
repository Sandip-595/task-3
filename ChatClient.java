import java.io.*;
import java.net.*;

/**
 * ChatClient
 * Sends and receives messages from server
 */
public class ChatClient {

    public static void main(String[] args) {

        String serverAddress = "localhost";
        int port = 1234;

        try {
            Socket socket = new Socket(serverAddress, port);
            System.out.println("Connected to chat server");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader keyboard =
                    new BufferedReader(new InputStreamReader(System.in));

            // Read server prompt for username
            System.out.println(in.readLine());

            // Send username to server
            String username = keyboard.readLine();
            out.println(username);

            // Thread to read messages from server
            new Thread(() -> {
                String msg;
                try {
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();

            // Read user messages and send to server
            String userMessage;
            while ((userMessage = keyboard.readLine()) != null) {
                out.println(userMessage);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
