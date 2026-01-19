import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceGUI extends JFrame {

    public AttendanceGUI() {
        setTitle("🕒 Member Attendance");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel idLabel = new JLabel("Enter Member ID:");
        JTextField idField = new JTextField(15);
        JButton checkInButton = new JButton("✅ Check In");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 10, 10));
        panel.add(idLabel);
        panel.add(idField);
        panel.add(new JLabel());
        panel.add(checkInButton);

        add(panel);

        checkInButton.addActionListener(e -> {
            int memberId;
            try {
                memberId = Integer.parseInt(idField.getText());

                Connection conn = DBConnection.getConnection();
                String sql = "INSERT INTO attendance (member_id) VALUES (?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, memberId);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Attendance marked!");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to mark attendance.");
                }

                stmt.close();
                conn.close();

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "❗ Invalid Member ID.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
