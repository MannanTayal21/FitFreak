import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class DeleteMemberGUI extends JFrame {
    private JTextField idField;
    private JButton deleteBtn;

    public DeleteMemberGUI() {
        setTitle("🗑️ Delete Member");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Member ID Field
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel("Member ID:"), gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        idField = new JTextField();
        panel.add(idField, gbc);

        // Delete Button
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(15, 0, 0, 0); gbc.anchor = GridBagConstraints.CENTER;
        deleteBtn = new JButton("Delete Member");
        deleteBtn.setBackground(new Color(220, 80, 80));
        deleteBtn.setForeground(Color.WHITE);
        panel.add(deleteBtn, gbc);

        add(panel);
        setVisible(true);

        deleteBtn.addActionListener(this::handleDelete);
    }

    private void handleDelete(ActionEvent e) {
        String memberId = idField.getText().trim();

        if (memberId.isEmpty()) {
            showError("Please enter a Member ID");
            return;
        }

        try {
            int id = Integer.parseInt(memberId);

            // Confirm deletion
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete member #" + id + " and all their attendance records?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection conn = getConnection();
                     PreparedStatement stmt = conn.prepareStatement(
                             "DELETE FROM members WHERE member_id = ?")) {

                    stmt.setInt(1, id);
                    int rows = stmt.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(this,
                                "Member and related records deleted successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                    } else {
                        showError("Member not found");
                    }
                }
            }
        } catch (NumberFormatException ex) {
            showError("Invalid Member ID - must be a number");
        } catch (SQLException ex) {
            showError("Database error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gym_db?useSSL=false",
                "root",
                "");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new DeleteMemberGUI();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}