
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class clientProcess implements Runnable {

    private final Socket clientSocket;
    private final int nb;

    public clientProcess(Socket socket, int nb) {
        this.clientSocket = socket;
        this.nb = nb;
    }

    @Override
    public void run() {
        try (
                ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream())
        ) {
            while (true) {
                operation op = (operation) in.readObject();
                int res = 0;
                switch (op.getOperator()) {
                    case '+': res = op.getOp1() + op.getOp2(); break;
                    case '-': res = op.getOp1() - op.getOp2(); break;
                    case '*': res = op.getOp1() * op.getOp2(); break;
                    case '/': res = (op.getOp2() != 0) ? op.getOp1() / op.getOp2() : 0; break;
                }
                op.setResult(res);

                ServeurMT.incrementAndLogOperations();

                out.writeObject(op);
                out.flush();
            }
        } catch (Exception e) {
            System.out.println("Client n°" + nb + " déconnecté.");
        }
    }
}
