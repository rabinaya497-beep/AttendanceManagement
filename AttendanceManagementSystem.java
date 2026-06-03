import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        students.add(new Student(101, "Arun"));
        students.add(new Student(102, "Priya"));
        students.add(new Student(103, "Kumar"));

        while (true) {
            System.out.println("\n===== Attendance Management System =====");
            System.out.println("1. View Students");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewStudents();
                    break;

                case 2:
                    markAttendance(sc);
                    break;

                case 3:
                    viewAttendance();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public static void viewStudents() {
        System.out.println("\nStudent List:");
        for (Student s : students) {
            System.out.println(s.getId() + " - " + s.getName());
        }
    }

    public static void markAttendance(Scanner sc) {
        System.out.println("\nMark Attendance");

        for (Student s : students) {
            System.out.print("Is " + s.getName() + " Present? (Y/N): ");
            String status = sc.next();

            if (status.equalsIgnoreCase("Y")) {
                s.setPresent(true);
            } else {
                s.setPresent(false);
            }
        }

        System.out.println("Attendance Marked Successfully!");
    }

    public static void viewAttendance() {
        System.out.println("\nAttendance Report");

        for (Student s : students) {
            String status = s.isPresent() ? "Present" : "Absent";
            System.out.println(s.getId() + " - " + s.getName() + " : " + status);
        }
    }
}