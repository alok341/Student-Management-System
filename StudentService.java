

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private List<Student> students;
    private int nextId;

    public StudentService() {
        loadData();
    }

    // Load data from file on startup
    private void loadData() {
        try {
            students = FileHandler.loadStudents();
            nextId = calculateNextId();
            System.out.println("Loaded " + students.size() + " students from file.");
        } catch (IOException e) {
            students = new ArrayList<>();
            nextId = 1;
            System.err.println("Error loading students: " + e.getMessage());
            System.out.println("Starting with empty student list.");
        }
    }

    private int calculateNextId() {
        return students.stream()
                .mapToInt(Student::getId)
                .max()
                .orElse(0) + 1;
    }

    // Save data to file
    private void saveData() throws StudentException {
        try {
            FileHandler.saveStudents(students);
        } catch (IOException e) {
            throw new StudentException("Failed to save student data: " + e.getMessage(), e);
        }
    }

    // Add new student
    public void addStudent(Student student) throws StudentException {
        // Validate for duplicate ID
        if (findStudentById(student.getId()) != null) {
            throw new StudentException("Student with ID " + student.getId() + " already exists.");
        }

        // Validate email uniqueness
        if (isEmailExists(student.getEmail())) {
            throw new StudentException("Student with email " + student.getEmail() + " already exists.");
        }

        students.add(student);
        if (student.getId() >= nextId) {
            nextId = student.getId() + 1;
        }
        saveData();
        System.out.println("Student added successfully!");
    }

    // Create and add student with auto-generated ID
    public void addStudent(String name, int age, String email, String course, double grade) throws StudentException {
        Student student = new Student(nextId++, name, age, email, course, grade);
        addStudent(student);
    }

    // View all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // Return copy to preserve encapsulation
    }

    // Find student by ID
    public Student findStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Check if email exists
    private boolean isEmailExists(String email) {
        return students.stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(email));
    }

    // Update student
    public void updateStudent(int id, String name, int age, String email, String course, double grade)
            throws StudentException {
        Student student = findStudentById(id);
        if (student == null) {
            throw new StudentException("Student with ID " + id + " not found.");
        }

        // Check if new email conflicts with another student
        if (!student.getEmail().equalsIgnoreCase(email) && isEmailExists(email)) {
            throw new StudentException("Email " + email + " is already used by another student.");
        }

        student.setName(name);
        student.setAge(age);
        student.setEmail(email);
        student.setCourse(course);
        student.setGrade(grade);

        saveData();
        System.out.println("Student updated successfully!");
    }

    // Delete student
    public void deleteStudent(int id) throws StudentException {
        Student student = findStudentById(id);
        if (student == null) {
            throw new StudentException("Student with ID " + id + " not found.");
        }

        students.remove(student);
        saveData();
        System.out.println("Student deleted successfully!");
    }

    // Search students by name (case-insensitive partial match)
    public List<Student> searchByName(String name) {
        String searchTerm = name.toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    // Search students by course
    public List<Student> searchByCourse(String course) {
        String searchTerm = course.toLowerCase();
        return students.stream()
                .filter(s -> s.getCourse().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    // Get students sorted by name
    public List<Student> getStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    // Get students sorted by grade (descending)
    public List<Student> getStudentsSortedByGrade() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGrade).reversed())
                .collect(Collectors.toList());
    }

    // Get statistics
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", students.size());

        if (!students.isEmpty()) {
            double avgGrade = students.stream()
                    .mapToDouble(Student::getGrade)
                    .average()
                    .orElse(0.0);
            stats.put("averageGrade", avgGrade);

            Student highestGrade = students.stream()
                    .max(Comparator.comparingDouble(Student::getGrade))
                    .orElse(null);
            stats.put("highestGrade", highestGrade);

            Student lowestGrade = students.stream()
                    .min(Comparator.comparingDouble(Student::getGrade))
                    .orElse(null);
            stats.put("lowestGrade", lowestGrade);

            // Count by course
            Map<String, Long> courseCount = students.stream()
                    .collect(Collectors.groupingBy(Student::getCourse, Collectors.counting()));
            stats.put("courseDistribution", courseCount);
        }

        return stats;
    }

    public int getNextId() {
        return nextId;
    }
}