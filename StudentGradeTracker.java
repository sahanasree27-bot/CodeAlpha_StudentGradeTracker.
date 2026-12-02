import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * CodeAlpha - Java Programming Task 1: Student Grade Tracker
 *
 * Console-based program that:
 *  - inputs and manages student grades (add / update / remove)
 *  - calculates average, highest and lowest scores
 *  - stores data in an ArrayList
 *  - displays a summary report of all students
 */
public class StudentGradeTracker {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("       STUDENT GRADE TRACKER         ");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateGrade();
                case 4 -> removeStudent();
                case 5 -> showStatistics();
                case 6 -> showSummaryReport();
                case 7 -> {
                    System.out.println("\nThank you for using Student Grade Tracker. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Update a student's grade");
        System.out.println("4. Remove a student");
        System.out.println("5. Show average, highest & lowest");
        System.out.println("6. Display summary report");
        System.out.println("7. Exit");
        System.out.println("--------------------------------");
    }

    // ---------- Input helpers ----------

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readGrade(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value < 0 || value > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Name cannot be empty.");
        }
    }

    private static Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    // ---------- Menu actions ----------

    private static void addStudent() {
        String name = readName("Enter student name: ");
        if (findStudent(name) != null) {
            System.out.println("A student with that name already exists. Use 'Update' instead.");
            return;
        }
        double grade = readGrade("Enter grade (0-100): ");
        students.add(new Student(name, grade));
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        System.out.printf("%n%-4s %-20s %-8s %-6s%n", "No.", "Name", "Grade", "Letter");
        System.out.println("----------------------------------------");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-4d %-20s %-8.2f %-6s%n",
                    i + 1, s.getName(), s.getGrade(), s.getLetterGrade());
        }
    }

    private static void updateGrade() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        String name = readName("Enter student name to update: ");
        Student s = findStudent(name);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        double grade = readGrade("Enter new grade (0-100): ");
        s.setGrade(grade);
        System.out.println("Grade updated successfully.");
    }

    private static void removeStudent() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        String name = readName("Enter student name to remove: ");
        Student s = findStudent(name);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        System.out.println("Student removed.");
    }

    // ---------- Calculations ----------

    private static double calculateAverage() {
        double sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return sum / students.size();
    }

    private static Student findHighest() {
        Student best = students.get(0);
        for (Student s : students) {
            if (s.getGrade() > best.getGrade()) {
                best = s;
            }
        }
        return best;
    }

    private static Student findLowest() {
        Student worst = students.get(0);
        for (Student s : students) {
            if (s.getGrade() < worst.getGrade()) {
                worst = s;
            }
        }
        return worst;
    }

    private static void showStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        Student high = findHighest();
        Student low = findLowest();
        System.out.printf("%nAverage score : %.2f%n", calculateAverage());
        System.out.printf("Highest score : %.2f (%s)%n", high.getGrade(), high.getName());
        System.out.printf("Lowest score  : %.2f (%s)%n", low.getGrade(), low.getName());
    }

    private static void showSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }
        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.printf("%-4s %-20s %-8s %-6s%n", "No.", "Name", "Grade", "Letter");
        System.out.println("------------------------------------");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-4d %-20s %-8.2f %-6s%n",
                    i + 1, s.getName(), s.getGrade(), s.getLetterGrade());
        }
        System.out.println("------------------------------------");
        Student high = findHighest();
        Student low = findLowest();
        System.out.println("Total students : " + students.size());
        System.out.printf("Average score  : %.2f%n", calculateAverage());
        System.out.printf("Highest score  : %.2f (%s)%n", high.getGrade(), high.getName());
        System.out.printf("Lowest score   : %.2f (%s)%n", low.getGrade(), low.getName());
        System.out.println("====================================");
    }
}
