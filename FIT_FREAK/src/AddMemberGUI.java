import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.Pattern;

public class AddMemberGUI extends JFrame {
    // Form components
    private JTextField nameField, ageField, emailField, phoneField;
    private JComboBox<String> membershipBox;
    private JRadioButton maleBtn, femaleBtn, otherBtn;
    private ButtonGroup genderGroup;
    private final Font font = new Font("Segoe UI", Font.PLAIN, 16);

    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public AddMemberGUI() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add New Member");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));

        // Title Panel
        JLabel titleLabel = new JLabel("Add New Member", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 240, 240));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name Field
        addFormField(formPanel, gbc, "Name:", 0);
        nameField = createTextField();
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        // Age Field
        addFormField(formPanel, gbc, "Age:", 1);
        ageField = createTextField();
        gbc.gridx = 1;
        formPanel.add(ageField, gbc);

        // Gender Radio Buttons
        addFormField(formPanel, gbc, "Gender:", 2);
        JPanel genderPanel = createGenderRadioButtons();
        gbc.gridx = 1;
        formPanel.add(genderPanel, gbc);

        // Email Field
        addFormField(formPanel, gbc, "Email:", 3);
        emailField = createTextField();
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        // Phone Field
        addFormField(formPanel, gbc, "Phone:", 4);
        phoneField = createTextField();
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        // Membership Plan
        addFormField(formPanel, gbc, "Membership:", 5);
        membershipBox = new JComboBox<>(new String[]{"Basic", "Standard", "Premium", "Pro+"});
        membershipBox.setFont(font);
        gbc.gridx = 1;
        formPanel.add(membershipBox, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(new Color(240, 240, 240));

        JButton addButton = createButton("Add Member", Color.decode("#4CAF50"));
        addButton.addActionListener(e -> addMember());

        JButton clearButton = createButton("Clear", Color.decode("#f44336"));
        clearButton.addActionListener(e -> clearForm());

        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, int yPos) {
        gbc.gridx = 0;
        gbc.gridy = yPos;
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(font);
        panel.add(jLabel, gbc);
    }

    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(font);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return field;
    }

    private JPanel createGenderRadioButtons() {
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        otherBtn = new JRadioButton("Other");

        maleBtn.setFont(font);
        femaleBtn.setFont(font);
        otherBtn.setFont(font);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panel.setBackground(new Color(240, 240, 240));
        panel.add(maleBtn);
        panel.add(femaleBtn);
        panel.add(otherBtn);

        return panel;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void addMember() {
        // Get form values
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String gender = maleBtn.isSelected() ? "Male" :
                femaleBtn.isSelected() ? "Female" :
                        otherBtn.isSelected() ? "Other" : "";
        String membership = (String) membershipBox.getSelectedItem();

        // Validate inputs
        if (!validateInputs(name, age, email, phone, gender)) {
            return;
        }

        // Database operation
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Check for existing member
            if (isMemberExists(conn, email, phone)) {
                JOptionPane.showMessageDialog(this,
                        "Member with this email/phone already exists!",
                        "Duplicate Entry",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Insert new member (don't include member_id - it auto-increments)
            String sql = "INSERT INTO members (name, age, gender, phone, email, membership_plan) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, name);
                stmt.setInt(2, Integer.parseInt(age));
                stmt.setString(3, gender);
                stmt.setString(4, phone);
                stmt.setString(5, email);
                stmt.setString(6, membership);

                int rowsAffected = stmt.executeUpdate();

                if (rowsAffected > 0) {
                    // Get the auto-generated member_id
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            int memberId = rs.getInt(1);
                            JOptionPane.showMessageDialog(this,
                                    "Member added successfully!\nMember ID: " + memberId,
                                    "Success",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                    clearForm();
                }
            }
        } catch (SQLException e) {
            showDatabaseError(e);
        }
    }

    private boolean validateInputs(String name, String age, String email, String phone, String gender) {
        if (name.isEmpty() || age.isEmpty() || email.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
            showError("All fields are required!");
            return false;
        }

        try {
            int ageValue = Integer.parseInt(age);
            if (ageValue < 16 || ageValue > 100) {
                showError("Age must be between 16-100");
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Age must be a number");
            return false;
        }

        if (!Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email)) {
            showError("Invalid email format");
            return false;
        }

        if (!Pattern.matches("\\d{10,15}", phone)) {
            showError("Phone must be 10-15 digits");
            return false;
        }

        return true;
    }

    private boolean isMemberExists(Connection conn, String email, String phone) throws SQLException {
        String sql = "SELECT member_id FROM members WHERE email = ? OR phone = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, phone);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    private void clearForm() {
        nameField.setText("");
        ageField.setText("");
        emailField.setText("");
        phoneField.setText("");
        genderGroup.clearSelection();
        membershipBox.setSelectedIndex(0);
        nameField.requestFocus();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
    }

    private void showDatabaseError(SQLException e) {
        String errorMsg;
        switch (e.getErrorCode()) {
            case 1062: errorMsg = "Member already exists (duplicate email/phone)"; break;
            case 1045: errorMsg = "Database access denied"; break;
            case 1146: errorMsg = "Table doesn't exist"; break;
            default: errorMsg = "Database error: " + e.getMessage();
        }

        JOptionPane.showMessageDialog(this,
                errorMsg,
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new AddMemberGUI();
        });
    }
}