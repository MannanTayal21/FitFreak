import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n🏋️‍♂️ FIT FREAK GYM MANAGEMENT SYSTEM");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Search Member");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    AddMember.main(null);
                    break;
                case 2:
                    ViewMembers.main(null);
                    break;
                case 3:
                    UpdateMember.main(null);
                    break;
                case 4:
                    DeleteMember.main(null);
                    break;
                case 5:
                    SearchMember.main(null);
                    break;
                case 6:
                    System.out.println("👋 Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 6);
    }
}
