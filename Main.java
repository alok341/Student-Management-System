
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static StudentService studentService;
    private static Scanner scanner;

    public static void main(String[] args) {
        studentService = new StudentService();
        scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("    STUDENT MANAGEMENT SYSTEM v1.0     ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        viewStatistics();
                        break;
                    case 7:
                        viewSortedStudents();
                        break;
                    case 8:
                        running = false;
                        System.out.println("Thank you for using Student Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1-8.");
                }
            } catch (StudentException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Students");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. View Statistics");
        System.out.println("7. View Sorted Students");
        System.out.println("8. Exit");
        System.out.println("------------------");
    }

    private static void addStudent() throws StudentException {
        System.out.println("\n--- ADD NEW STUDENT ---");
        System.out.println("Next available ID: " + studentService.getNextId());

        String name = getStringInput("Enter name: ");
        int age = getIntInput("Enter age (16-100): ");
        String email = getStringInput("Enter email: ");
        String course = getStringInput("Enter course: ");
        double grade = getDoubleInput("Enter grade (0-100): ");

        studentService.addStudent(name, age, email, course, grade);
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();

        System.out.println("\n--- ALL STUDENTS (" + students.size() + ") ---");
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private static void searchStudent() {
        System.out.println("\n--- SEARCH STUDENTS ---");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Course");
        System.out.println("3. Search by ID");

        int choice = getIntInput("Enter choice: ");

        switch (choice) {
            case 1:
                String name = getStringInput("Enter name to search: ");
                List<Student> nameResults = studentService.searchByName(name);
                displaySearchResults(nameResults, "name: " + name);
                break;
            case 2:
                String course = getStringInput("Enter course to search: ");
                List<Student> courseResults = studentService.searchByCourse(course);
                displaySearchResults(courseResults, "course: " + course);
                break;
            case 3:
                int id = getIntInput("Enter ID to search: ");
                Student student = studentService.findStudentById(id);
                if (student != null) {
                    System.out.println("\nStudent found:");
                    System.out.println(student);
                } else {
                    System.out.println("No student found with ID: " + id);
                }
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private static void displaySearchResults(List<Student> results, String searchTerm) {
        System.out.println("\n--- Search results for " + searchTerm + " (" + results.size() + " found) ---");
        if (results.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : results) {
                System.out.println(s);
            }
        }
    }

    private static void updateStudent() throws StudentException {
        System.out.println("\n--- UPDATE STUDENT ---");
        int id = getIntInput("Enter student ID to update: ");

        Student existing = studentService.findStudentById(id);
        if (existing == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("Current details: " + existing);
        System.out.println("Enter new details (press Enter to keep current value):");

        String name = getStringInputWithDefault("Name [" + existing.getName() + "]: ", existing.getName());
        String ageStr = getStringInputWithDefault("Age [" + existing.getAge() + "]: ", String.valueOf(existing.getAge()));
        int age = Integer.parseInt(ageStr);
        String email = getStringInputWithDefault("Email [" + existing.getEmail() + "]: ", existing.getEmail());
        String course = getStringInputWithDefault("Course [" + existing.getCourse() + "]: ", existing.getCourse());
        String gradeStr = getStringInputWithDefault("Grade [" + existing.getGrade() + "]: ", String.valueOf(existing.getGrade()));
        double grade = Double.parseDouble(gradeStr);

        studentService.updateStudent(id, name, age, email, course, grade);
    }

    private static void deleteStudent() throws StudentException {
        System.out.println("\n--- DELETE STUDENT ---");
        int id = getIntInput("Enter student ID to delete: ");

        Student student = studentService.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("Student to delete: " + student);
        String confirm = getStringInput("Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            studentService.deleteStudent(id);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void viewStatistics() {
        System.out.println("\n--- STUDENT STATISTICS ---");
        Map<String, Object> stats = studentService.getStatistics();

        System.out.println("Total Students: " + stats.get("totalStudents"));

        if (stats.containsKey("averageGrade")) {
            System.out.printf("Average Grade: %.2f%%\n", (double) stats.get("averageGrade"));
            System.out.println("Highest Grade: " + stats.get("highestGrade"));
            System.out.println("Lowest Grade: " + stats.get("lowestGrade"));

            System.out.println("\n--- Course Distribution ---");
            @SuppressWarnings("unchecked")
            Map<String, Long> courseDist = (Map<String, Long>) stats.get("courseDistribution");
            for (Map.Entry<String, Long> entry : courseDist.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue() + " student(s)");
            }
        }
    }

    private static void viewSortedStudents() {
        System.out.println("\n--- SORT STUDENTS ---");
        System.out.println("1. Sort by Name (A-Z)");
        System.out.println("2. Sort by Grade (Highest to Lowest)");

        int choice = getIntInput("Enter choice: ");
        List<Student> sortedList;

        switch (choice) {
            case 1:
                sortedList = studentService.getStudentsSortedByName();
                System.out.println("\n--- Students Sorted by Name ---");
                break;
            case 2:
                sortedList = studentService.getStudentsSortedByGrade();
                System.out.println("\n--- Students Sorted by Grade (Highest to Lowest) ---");
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        if (sortedList.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : sortedList) {
                System.out.println(s);
            }
        }
    }

    // Utility input methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static String getStringInputWithDefault(String prompt, String defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
}