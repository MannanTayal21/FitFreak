import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateMember {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("✏️ Update Gym Member Details");

        System.out.print("Enter Member ID to update: ");
        int memberId = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        System.out.println("What do you want to update?");
        System.out.println("1. Phone");
        System.out.println("2. Email");
        System.out.println("3. Membership Plan");

        System.out.print("Choose option (1-3): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        String column = null;
        String newValue = null;

        switch (choice) {
            case 1:
                column = "phone";
                System.out.print("Enter new phone number: ");
                newValue = scanner.nextLine();
                break;
            case 2:
                column = "email";
                System.out.print("Enter new email: ");
                newValue = scanner.nextLine();
                break;
            case 3:
                column = "membership_plan";
                System.out.print("Enter new membership plan: ");
                newValue = scanner.nextLine();
                break;
            default:
                System.out.println("❌ Invalid choice.");
                return;
        }

        String sql = "UPDATE members SET " + column + " = ? WHERE member_id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newValue);
            stmt.setInt(2, memberId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Member info updated successfully!");
            } else {
                System.out.println("❌ No member found with that ID.");
            }

            stmt.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
