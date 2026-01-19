import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateMemberGUI extends JFrame {

    private JTextField idField, newValueField;
    private JComboBox<String> fieldSelector;
    private JButton updateBtn;

    public UpdateMemberGUI() {
        setTitle("✏️ Update Member");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Member ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Field to Update:"));
        fieldSelector = new JComboBox<>(new String[]{"Phone", "Email", "Membership Plan"});
        panel.add(fieldSelector);

        panel.add(new JLabel("New Value:"));
        newValueField = new JTextField();
        panel.add(newValueField);

        updateBtn = new JButton("Update Member");
        panel.add(updateBtn);

        panel.add(new JLabel("")); // for spacing

        add(panel);
        setVisible(true);

        updateBtn.addActionListener(this::handleUpdate);
    }

    private void handleUpdate(ActionEvent e) {
        String memberId = idField.getText();
        String newValue = newValueField.getText();
        String selectedField = (String) fieldSelector.getSelectedItem();

        if (memberId.isEmpty() || newValue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields.");
            return;
        }

        String dbField = switch (selectedField) {
            case "Phone" -> "phone";
            case "Email" -> "email";
            case "Membership Plan" -> "membership_plan";
            default -> "";
        };

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "UPDATE members SET " + dbField + " = ? WHERE member_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newValue);
            stmt.setInt(2, Integer.parseInt(memberId));

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "✅ Member updated successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Member not found.");
            }

            stmt.close();
            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
