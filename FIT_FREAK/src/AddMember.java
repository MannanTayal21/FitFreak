import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddMember {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("👤 Add New Gym Member");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Gender (Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Membership Plan (Monthly/Quarterly/Yearly): ");
        String plan = scanner.nextLine();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO members (name, age, gender, phone, email, membership_plan) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, gender);
            stmt.setString(4, phone);
            stmt.setString(5, email);
            stmt.setString(6, plan);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Member added successfully!");
            } else {
                System.out.println("❌ Failed to add member.");
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
