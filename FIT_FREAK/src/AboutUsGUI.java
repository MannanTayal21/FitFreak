import javax.swing.*;
import java.awt.*;

public class AboutUsGUI extends JFrame {

    public AboutUsGUI() {
        setTitle("About FIT FREAK");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setUndecorated(true); // Set to true for opacity effects

        JPanel panel = new JPanel();
        panel.setBackground(new Color(40, 40, 40));
        panel.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("🏋️‍♂️ FIT FREAK", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Main Text
        JTextArea aboutText = new JTextArea();
        aboutText.setText("Welcome to FIT FREAK!\n\n"
                + "This application helps manage gym members, attendance, and staff easily.\n\n"
                + "Version: 1.0.0\n"
                + "Developed by: Danish\n"
                + "Technologies: Java, MySQL, Swing\n\n"
                + "Thank you for using our system!");
        aboutText.setFont(new Font("Arial", Font.PLAIN, 16));
        aboutText.setForeground(Color.LIGHT_GRAY);
        aboutText.setBackground(new Color(40, 40, 40));
        aboutText.setEditable(false);
        aboutText.setLineWrap(true);
        aboutText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(aboutText);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JLabel footerLabel = new JLabel("© 2025 FIT FREAK", SwingConstants.CENTER);
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        footerLabel.setForeground(Color.GRAY);
        panel.add(footerLabel, BorderLayout.SOUTH);

        add(panel);

        // Call fade-in animation
        fadeIn();
    }

    private void fadeIn() {
        // Set opacity to 0 initially
        setOpacity(0f);
        setVisible(true);

        // Gradually increase opacity
        new Thread(() -> {
            try {
                for (float i = 0f; i <= 1f; i += 0.05f) {
                    Thread.sleep(40);
                    setOpacity(i);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.noddraw", "true");
        new AboutUsGUI();
    }
}