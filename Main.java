import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== Capstone Student Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by Name");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Save and Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1:
                        Student s = new Student();
                        s.inputDetails();
                        manager.addStudent(s);
                        break;

                    case 2:
                        manager.viewAllStudents();
                        break;

                    case 3:
                        System.out.print("Enter name to search: ");
                        String name = sc.nextLine();
                        Student found = manager.searchStudent(name);
                        found.displayDetails();
                        break;

                    case 4:
                        System.out.print("Enter name to delete: ");
                        String del = sc.nextLine();
                        manager.deleteStudent(del);
                        System.out.println("Student record deleted.");
                        break;

                    case 5:
                        manager.sortByMarks();
                        manager.viewAllStudents();
                        break;

                    case 6:
                        manager.saveToFile();
                        System.out.println("Saved and exiting.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (StudentNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}


