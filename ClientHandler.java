import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {
    Socket socket;
    BufferedReader in;
    PrintWriter out;

    public ClientHandler(Socket socket) throws Exception {
        this.socket = socket;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void run() {
        try {
            String msg;
            while ((msg = in.readLine()) != null) {
                for (ClientHandler client : Server.clients) {
                    client.out.println(msg);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}