import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewMembersGUI extends JFrame {

    JTextField searchField;
    JComboBox<String> filterBox;
    JTable table;
    DefaultTableModel model;

    public ViewMembersGUI() {
        setTitle("View Members");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Panel: Search + Filter
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(20);
        searchField.setToolTipText("Search by Name, Email or Phone");

        filterBox = new JComboBox<>(new String[]{"All Plans", "Basic", "Standard", "Premium", "Pro+"});
        JButton searchButton = new JButton("🔍 Search");

        searchButton.addActionListener(e -> loadMembers());
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                loadMembers();
            }
        });
        filterBox.addActionListener(e -> loadMembers());

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(filterBox);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        // Table - Updated column names to match your database
        model = new DefaultTableModel(new String[]{"Member ID", "Name", "Email", "Phone", "Membership Plan", "Join Date"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Initial Load
        loadMembers();

        setVisible(true);
    }

    private void loadMembers() {
        model.setRowCount(0); // Clear table

        String keyword = searchField.getText().trim();
        String planFilter = filterBox.getSelectedItem().toString();

        String query = "SELECT member_id, name, email, phone, membership_plan, join_date FROM members WHERE " +
                "(name LIKE ? OR email LIKE ? OR phone LIKE ?)";
        if (!planFilter.equals("All Plans")) {
            query += " AND membership_plan = ?";
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");
            stmt.setString(3, "%" + keyword + "%");

            if (!planFilter.equals("All Plans")) {
                stmt.setString(4, planFilter);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("member_id"),  // Changed from "id"
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("membership_plan"),  // Changed from "membership"
                        rs.getDate("join_date")  // Changed from "trainer"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load members: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewMembersGUI());
    }
}