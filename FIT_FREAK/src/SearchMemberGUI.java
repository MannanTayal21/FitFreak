import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchMemberGUI extends JFrame {

    private JTextField idField;
    private JButton searchBtn;

    public SearchMemberGUI() {
        setTitle("🔍 Search Member");
        setSize(350, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Member ID:"));
        idField = new JTextField();
        panel.add(idField);

        searchBtn = new JButton("Search");
        panel.add(searchBtn);
        panel.add(new JLabel()); // spacer

        add(panel);
        setVisible(true);

        searchBtn.addActionListener(this::handleSearch);
    }

    private void handleSearch(ActionEvent e) {
        String memberId = idField.getText();

        if (memberId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter a Member ID.");
            return;
        }

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM members WHERE member_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(memberId));

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                StringBuilder memberInfo = new StringBuilder();
                memberInfo.append("📋 Member Details\n\n");
                memberInfo.append("Name: ").append(rs.getString("name")).append("\n");
                memberInfo.append("Age: ").append(rs.getInt("age")).append("\n");
                memberInfo.append("Gender: ").append(rs.getString("gender")).append("\n");
                memberInfo.append("Phone: ").append(rs.getString("phone")).append("\n");
                memberInfo.append("Email: ").append(rs.getString("email")).append("\n");
                memberInfo.append("Membership Plan: ").append(rs.getString("membership_plan")).append("\n");

                JOptionPane.showMessageDialog(this, memberInfo.toString(), "Member Found ✅", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "❌ Member not found.");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
