import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class ChatGUI {
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    JTextArea chatArea;
    JTextField messageField;
    String username;

    public ChatGUI(String username) {
        this.username = username;

        JFrame frame = new JFrame("Chat - " + username);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        messageField = new JTextField();
        JButton sendBtn = new JButton("Send");

        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(messageField, BorderLayout.CENTER);
        panel.add(sendBtn, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);

        sendBtn.addActionListener(e -> sendMessage());

        frame.setVisible(true);

        connectToServer();
    }

    void connectToServer() {
        try {
            socket = new Socket("localhost", 1234);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        chatArea.append(msg + "\n");
                    }
                } catch (Exception e) {}
            }).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void sendMessage() {
        String msg = messageField.getText();
        out.println(username + ": " + msg);
        messageField.setText("");
    }
}
