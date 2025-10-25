import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class client {
    public static void main(String[] args) {
        String serverAddress = "192.168.43.116"; 
        int port = 1234;
        System.out.println("Je suis un client pas encore connecté…");
        try (
                Socket socket = new Socket(serverAddress, port);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connecté au serveur de calculatrice.");
            System.out.println("Entrez vos opérations (ex: 5 + 3) ou 'exit' pour quitter.");

            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();
                if ("exit".equalsIgnoreCase(input)) break;

                String[] parts = input.split(" ");
                if (parts.length != 3) {
                    System.out.println("Format invalide. Veuillez utiliser : nombre operateur nombre");
                    continue;
                }

                int op1 = Integer.parseInt(parts[0]);
                char operator = parts[1].charAt(0);
                int op2 = Integer.parseInt(parts[2]);

                
                operation op = new operation(op1, op2, operator);
                out.writeObject(op);
                out.flush();

                
                operation resultOp = (operation) in.readObject();
                System.out.println("Résultat : " + resultOp.getResult());
            }
        } catch (Exception e) {
            System.err.println("Erreur client : " + e.getMessage());
        }
    }
}
