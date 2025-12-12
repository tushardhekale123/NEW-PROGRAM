import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginPage extends JFrame implements ActionListener {
    // Components
    JLabel userLabel, passLabel, messageLabel;
    JTextField userText;
    JPasswordField passText;
    JButton loginButton;

    // Hardcoded login credentials
    final String USERNAME = "admin";
    final String PASSWORD = "1234";

    LoginPage() {
        // Frame properties
        setTitle("Login Page");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window

        // Panel for layout
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Username Label
        userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 20, 80, 25);
        panel.add(userLabel);

        // Username Text Field
        userText = new JTextField(20);
        userText.setBounds(120, 20, 165, 25);
        panel.add(userText);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 60, 80, 25);
        panel.add(passLabel);

        // Password Field
        passText = new JPasswordField(20);
        passText.setBounds(120, 60, 165, 25);
        panel.add(passText);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(120, 100, 80, 25);
        loginButton.addActionListener(this);
        panel.add(loginButton);

        // Message Label
        messageLabel = new JLabel("");
        messageLabel.setBounds(30, 130, 300, 25);
        panel.add(messageLabel);

        // Add panel to frame
        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String user = userText.getText();
        String pass = new String(passText.getPassword());

        if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
            messageLabel.setForeground(Color.GREEN);
            messageLabel.setText("Login successful!");
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Invalid username or password.");
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
