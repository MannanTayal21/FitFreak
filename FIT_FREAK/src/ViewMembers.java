import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewMembers {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            String sql = "SELECT * FROM members";
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("📋 Gym Members List:");
            System.out.println("----------------------------------------");
            System.out.printf("%-5s %-15s %-5s %-8s %-15s %-10s\n", "ID", "Name", "Age", "Gender", "Phone", "Plan");
            System.out.println("----------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("member_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                String phone = rs.getString("phone");
                String plan = rs.getString("membership_plan");

                System.out.printf("%-5d %-15s %-5d %-8s %-15s %-10s\n", id, name, age, gender, phone, plan);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
