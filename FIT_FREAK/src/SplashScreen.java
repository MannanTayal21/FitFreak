import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    JProgressBar progressBar;

    public SplashScreen() {
        setTitle("Welcome to FIT FREAK");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setUndecorated(true); // No default window bar

        // Background panel
        JPanel background = new JPanel();
        background.setBackground(new Color(30, 30, 30));
        background.setLayout(new BorderLayout());

        // Title Label
        JLabel titleLabel = new JLabel("🏋️‍♂️ FIT FREAK", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        background.add(titleLabel, BorderLayout.CENTER);

        // Progress Bar
        progressBar = new JProgressBar();
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setForeground(new Color(0, 204, 106));
        progressBar.setBackground(Color.WHITE);
        progressBar.setStringPainted(true);
        background.add(progressBar, BorderLayout.SOUTH);

        add(background);

        setVisible(true);

        startLoading();
    }

    private void startLoading() {
        // Thread to simulate loading
        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(20); // speed of loading
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                progressBar.setValue(i);
            }

            // When loading finished, open MainDashboard
            new MainDashboard().setVisible(true);
            dispose(); // Close splash screen
        }).start();
    }

    public static void main(String[] args) {
        new SplashScreen();
    }
}
