import java.io.*;
import java.net.*;
import java.util.*;

/**
 * ChatServer
 * Accepts multiple clients and broadcasts messages
 */
public class ChatServer {

    // Thread-safe set for active clients
    private static Set<ClientHandler> clients =
            Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {

        int port = 1234;
        System.out.println("Chat Server started on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler clientHandler =
                        new ClientHandler(socket);

                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Send message to all clients
    public static void broadcast(String message,
                                 ClientHandler excludeUser) {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                if (client != excludeUser) {
                    client.sendMessage(message);
                }
            }
        }
    }

    public static void removeClient(ClientHandler clientHandler) {
        clients.remove(clientHandler);
    }
}
