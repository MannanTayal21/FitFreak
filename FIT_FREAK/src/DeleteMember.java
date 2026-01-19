import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteMember {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🗑️ Delete Gym Member");
        System.out.print("Enter Member ID or Email to delete: ");
        String input = scanner.nextLine();

        String sql;
        boolean isNumeric = input.matches("\\d+"); // Check if input is all digits

        if (isNumeric) {
            sql = "DELETE FROM members WHERE member_id = ?";
        } else {
            sql = "DELETE FROM members WHERE email = ?";
        }

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            if (isNumeric) {
                stmt.setInt(1, Integer.parseInt(input));
            } else {
                stmt.setString(1, input);
            }

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Member deleted successfully.");
            } else {
                System.out.println("❌ No member found with that ID or email.");
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
