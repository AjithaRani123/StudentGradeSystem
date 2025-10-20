import java.util.*;

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> studentGrades = new HashMap<>();
        int choice;

        do {
            System.out.println("\n=== STUDENT GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student and Grade");
            System.out.println("2. View All Students");
            System.out.println("3. Sort Students by Grade");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // to clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Grade (0-100): ");
                    int grade = sc.nextInt();
                    studentGrades.put(name, grade);
                    System.out.println("✅ Student added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Student List ---");
                    for (String s : studentGrades.keySet()) {
                        System.out.println("Name: " + s + " | Grade: " + studentGrades.get(s));
                    }
                    break;

                case 3:
                    System.out.println("\n--- Sorted by Grade ---");
                    // Convert HashMap to List for sorting
                    List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(studentGrades.entrySet());
                    sortedList.sort(Map.Entry.comparingByValue(Comparator.reverseOrder())); // highest first

                    for (Map.Entry<String, Integer> entry : sortedList) {
                        System.out.println("Name: " + entry.getKey() + " | Grade: " + entry.getValue());
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
        sc.close();
    }
}