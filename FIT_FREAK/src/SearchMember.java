import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchMember {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🔎 Search Gym Member");
        System.out.print("Search by (id/email): ");
        String type = scanner.nextLine().trim().toLowerCase();

        String input;
        String sql;

        switch (type) {
            case "id":
                System.out.print("Enter Member ID: ");
                input = scanner.nextLine();
                sql = "SELECT * FROM members WHERE member_id = ?";
                break;
            case "email":
                System.out.print("Enter Member Email: ");
                input = scanner.nextLine();
                sql = "SELECT * FROM members WHERE email = ?";
                break;
            default:
                System.out.println("❌ Invalid option.");
                return;
        }

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            if (type.equals("id")) {
                stmt.setInt(1, Integer.parseInt(input));
            } else {
                stmt.setString(1, input);
            }

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("✅ Member Found:");
                System.out.println("ID: " + rs.getInt("member_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Plan: " + rs.getString("membership_plan"));
            } else {
                System.out.println("❌ Member not found.");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
