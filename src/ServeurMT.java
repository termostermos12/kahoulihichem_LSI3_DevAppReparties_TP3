
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class ServeurMT {


    private static final AtomicInteger operationCounter = new AtomicInteger(0);

    public static void main(String[] args) {
        
        int nb = 0;

        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("le serveur en attente la connection de client");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                nb++;
                System.out.println("Client n°" + nb + " connecté (" + clientSocket.getRemoteSocketAddress() + ").");

                clientProcess clientProc = new clientProcess(clientSocket, nb);
                new Thread(clientProc).start();
            }
        } catch (IOException e) {
            System.err.println("Erreur sur le serveur : " + e.getMessage());
        }
    }

    public static void incrementAndLogOperations() {
        int count = operationCounter.incrementAndGet();
        System.out.println("Nombre total d'opérations traitées : " + count);
    }
}