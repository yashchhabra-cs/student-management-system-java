import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            if (!prompt.isEmpty()) System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    private static String readString(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            printMenu();
            int choice = readInt(sc, "");

            switch (choice) {
                case 1: {
                    int id = readInt(sc, "Enter ID (number): ");
                    String name = readString(sc, "Enter Name: ");
                    int age = readInt(sc, "Enter Age: ");
                    String course = readString(sc, "Enter Course: ");

                    boolean added = service.addStudent(new Student(id, name, age, course));
                    if (added) System.out.println("✅ Student added successfully!");
                    else System.out.println("❌ Student ID already exists. Try another ID.");
                    break;
                }
                case 2: {
                    ArrayList<Student> students = service.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (Student s : students) System.out.println(s);
                    }
                    break;
                }
                case 3: {
                    int id = readInt(sc, "Enter ID to search: ");
                    Student s = service.findStudentById(id);
                    if (s == null) System.out.println("❌ Student not found.");
                    else System.out.println("✅ Found: " + s);
                    break;
                }
                case 4: {
                    int id = readInt(sc, "Enter ID to update: ");
                    Student existing = service.findStudentById(id);
                    if (existing == null) {
                        System.out.println("❌ Student not found.");
                        break;
                    }

                    String newName = readString(sc, "Enter new Name: ");
                    int newAge = readInt(sc, "Enter new Age: ");
                    String newCourse = readString(sc, "Enter new Course: ");

                    boolean updated = service.updateStudent(id, newName, newAge, newCourse);
                    System.out.println(updated ? "✅ Student updated!" : "❌ Update failed.");
                    break;
                }
                case 5: {
                    int id = readInt(sc, "Enter ID to delete: ");
                    boolean deleted = service.deleteStudent(id);
                    System.out.println(deleted ? "✅ Student deleted!" : "❌ Student not found.");
                    break;
                }
                case 6:
                    System.out.println("👋 Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Invalid option. Choose 1-6.");
            }
        }
    }
}
