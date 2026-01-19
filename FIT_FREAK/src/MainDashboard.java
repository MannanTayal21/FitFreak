import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.InputStream;
import java.net.URL;

public class MainDashboard extends JFrame implements ActionListener {

    JButton attendanceBtn, addBtn, viewBtn, updateBtn, deleteBtn, searchBtn, exitBtn;
    Font poppinsFont;

    public MainDashboard() {
        setTitle("🏋️ FIT FREAK - Gym Management System");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        loadFont();

        // ---------- Top Panel ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        topPanel.setBackground(new Color(45, 45, 45));

        JLabel logoLabel = new JLabel();
        URL logoURL = getClass().getClassLoader().getResource("logo/FF.png");
        if (logoURL != null) {
            ImageIcon logoIcon = new ImageIcon(
                    new ImageIcon(logoURL).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
            );
            logoLabel.setIcon(logoIcon);
        }

        JLabel title = new JLabel("FIT FREAK - GYM DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(poppinsFont.deriveFont(Font.BOLD, 22f));

        topPanel.add(logoLabel);
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // ---------- Main Content Area ----------
        JPanel mainPanel = new JPanel(new BorderLayout());

        // ---------- Side Navigation Panel ----------
        JPanel sidePanel = new JPanel(new GridLayout(7, 1, 10, 10));
        sidePanel.setBackground(new Color(30, 30, 30));
        sidePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        attendanceBtn = createStyledButton("Attendance", "attendance");
        addBtn = createStyledButton("Add Member", "add");
        viewBtn = createStyledButton("View Members", "view");
        updateBtn = createStyledButton("Update Member", "update");
        deleteBtn = createStyledButton("Delete Member", "delete");
        searchBtn = createStyledButton("Search Member", "search");
        exitBtn = createStyledButton("Exit", "exit");

        JButton[] buttons = {
                attendanceBtn, addBtn, viewBtn, updateBtn, deleteBtn, searchBtn, exitBtn
        };
        for (JButton btn : buttons) {
            sidePanel.add(btn);
        }

        attendanceBtn.addActionListener(e -> new AttendanceGUI());
        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        exitBtn.addActionListener(e -> System.exit(0));

        mainPanel.add(sidePanel, BorderLayout.WEST);

        // ---------- Center Image Panel ----------
        JPanel imagePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image if available - UPDATED PATH
                URL imageURL = getClass().getClassLoader().getResource("background/gym_bg.png");
                if (imageURL != null) {
                    ImageIcon imageIcon = new ImageIcon(imageURL);
                    Image image = imageIcon.getImage();
                    // Scale image to fit panel while maintaining aspect ratio
                    double imgRatio = (double) imageIcon.getIconWidth() / imageIcon.getIconHeight();
                    double panelRatio = (double) getWidth() / getHeight();

                    if (imgRatio > panelRatio) {
                        // Image is wider than panel
                        int newHeight = getHeight();
                        int newWidth = (int) (newHeight * imgRatio);
                        g.drawImage(image, (getWidth() - newWidth)/2, 0, newWidth, newHeight, this);
                    } else {
                        // Image is taller than panel
                        int newWidth = getWidth();
                        int newHeight = (int) (newWidth / imgRatio);
                        g.drawImage(image, 0, (getHeight() - newHeight)/2, newWidth, newHeight, this);
                    }
                } else {
                    // Fallback gradient background
                    Graphics2D g2d = (Graphics2D) g;
                    GradientPaint gradient = new GradientPaint(
                            0, 0, new Color(50, 50, 50),
                            getWidth(), getHeight(), new Color(30, 30, 30)
                    );
                    g2d.setPaint(gradient);
                    g2d.fillRect(0, 0, getWidth(), getHeight());

                    // Add text if no image
                    g2d.setColor(new Color(255, 255, 255, 100));
                    g2d.setFont(poppinsFont.deriveFont(Font.BOLD, 36f));
                    String message = "FIT FREAK GYM MANAGEMENT";
                    FontMetrics fm = g2d.getFontMetrics();
                    int x = (getWidth() - fm.stringWidth(message)) / 2;
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2d.drawString(message, x, y);
                }
            }
        };
        imagePanel.setPreferredSize(new Dimension(700, 600));

        mainPanel.add(imagePanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadFont() {
        try {
            InputStream fontStream = getClass().getClassLoader().getResourceAsStream("font/Poppins-Regular.ttf");
            if (fontStream != null) {
                poppinsFont = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(18f);
                GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(poppinsFont);
            } else {
                System.out.println("⚠️ Font not found.");
                poppinsFont = new Font("Segoe UI", Font.PLAIN, 16);
            }
        } catch (Exception e) {
            e.printStackTrace();
            poppinsFont = new Font("Segoe UI", Font.PLAIN, 16);
        }
    }

    private JButton createStyledButton(String text, String iconName) {
        JButton button = new JButton("  " + text);
        button.setFont(poppinsFont);
        button.setBackground(new Color(60, 63, 65));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));

        URL iconURL = getClass().getClassLoader().getResource("icon/" + iconName + ".png");
        if (iconURL != null) {
            ImageIcon icon = new ImageIcon(
                    new ImageIcon(iconURL).getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH)
            );
            button.setIcon(icon);
        } else {
            System.out.println("⚠️ Icon not found for: " + iconName);
        }

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(75, 110, 175));
                button.setBorder(BorderFactory.createLineBorder(Color.CYAN));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(60, 63, 65));
                button.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
            }
        });

        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            new AddMemberGUI();
        } else if (e.getSource() == viewBtn) {
            new ViewMembersGUI();
        } else if (e.getSource() == updateBtn) {
            new UpdateMemberGUI();
        } else if (e.getSource() == deleteBtn) {
            new DeleteMemberGUI();
        } else if (e.getSource() == searchBtn) {
            new SearchMemberGUI();




        }
    }

    public static void main(String[] args) {

      SplashScreen.main(args);

    }
}