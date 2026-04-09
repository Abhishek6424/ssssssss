import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginGUI {
    public LoginGUI() {
        JFrame frame = new JFrame("ChatFlow Login");
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(4, 1));

        JTextField email = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        frame.add(email);
        frame.add(password);
        frame.add(loginBtn);
        frame.add(registerBtn);

        loginBtn.addActionListener(e -> {
            if (Database.login(email.getText(), new String(password.getPassword()))) {
                frame.dispose();
                new ChatGUI(email.getText());
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Login");
            }
        });

        registerBtn.addActionListener(e -> {
            if (Database.register(email.getText(), new String(password.getPassword()))) {
                JOptionPane.showMessageDialog(frame, "Registered!");
            } else {
                JOptionPane.showMessageDialog(frame, "User exists!");
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new LoginGUI();
    }
}
