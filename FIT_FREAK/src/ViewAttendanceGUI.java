import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewAttendanceGUI extends JFrame {

    public ViewAttendanceGUI() {
        setTitle("📆 Member Attendance History");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Table column names matching the database fields
        String[] columnNames = {"Entry ID", "Member ID", "Name", "Date"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            // Use the correct field names from your attendance table
            String sql = "SELECT a.entry_id, a.member_id, m.name, a.date " +
                    "FROM attendance a " +
                    "JOIN members m ON a.member_id = m.member_id " +
                    "ORDER BY a.date DESC";

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int entryId = rs.getInt("entry_id");
                int memberId = rs.getInt("member_id");
                String name = rs.getString("name");
                String date = rs.getString("date");

                model.addRow(new Object[]{entryId, memberId, name, date});
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage());
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        setVisible(true);
    }
}
