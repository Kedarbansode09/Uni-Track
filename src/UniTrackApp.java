import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class UniTrackApp {
    private final List<Student> students = new ArrayList<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<String, Set<String>> enrollments = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    registerStudent();
                    break;
                case "2":
                    addCourse();
                    break;
                case "3":
                    enrollStudent();
                    break;
                case "4":
                    listStudents();
                    break;
                case "5":
                    listCourses();
                    break;
                case "6":
                    searchStudent();
                    break;
                case "7":
                    searchCourse();
                    break;
                case "8":
                    viewEnrollments();
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== UniTrack Menu ===");
        System.out.println("1. Register student");
        System.out.println("2. Add course");
        System.out.println("3. Enroll student in course");
        System.out.println("4. List students");
        System.out.println("5. List courses");
        System.out.println("6. Search student");
        System.out.println("7. Search course");
        System.out.println("8. View enrollments");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void registerStudent() {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty() || findStudentById(id) != null) {
            System.out.println("Invalid or duplicate ID.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter student email: ");
        String email = scanner.nextLine().trim();
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return;
        }

        students.add(new Student(id, name, email));
        System.out.println("Student registered.");
    }

    private void addCourse() {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine().trim().toUpperCase();
        if (code.isEmpty() || courses.containsKey(code)) {
            System.out.println("Invalid or duplicate course code.");
            return;
        }

        System.out.print("Enter course title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        courses.put(code, new Course(code, title));
        System.out.println("Course added.");
    }

    private void enrollStudent() {
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine().trim();
        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter course code: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        Set<String> studentCourses = enrollments.get(studentId);
        if (studentCourses == null) {
            studentCourses = new HashSet<>();
            enrollments.put(studentId, studentCourses);
        }

        if (studentCourses.contains(courseCode)) {
            System.out.println("Student is already enrolled in this course.");
            return;
        }

        studentCourses.add(courseCode);
        System.out.println("Enrollment successful.");
    }

    private void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n--- Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n--- Courses ---");
        for (Course c : courses.values()) {
            System.out.println(c);
        }
    }

    private void searchStudent() {
        System.out.print("Search by ID or name: ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;

        for (Student s : students) {
            if (s.getId().toLowerCase().equals(query) || s.getName().toLowerCase().contains(query)) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching student found.");
        }
    }

    private void searchCourse() {
        System.out.print("Search by code or title: ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;

        for (Course c : courses.values()) {
            if (c.getCode().toLowerCase().equals(query) || c.getTitle().toLowerCase().contains(query)) {
                System.out.println(c);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching course found.");
        }
    }

    private void viewEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments yet.");
            return;
        }

        System.out.println("\n--- Enrollments ---");
        for (Map.Entry<String, Set<String>> entry : enrollments.entrySet()) {
            Student student = findStudentById(entry.getKey());
            if (student == null) {
                continue;
            }

            System.out.println(student.getName() + " (" + student.getId() + "):");
            for (String courseCode : entry.getValue()) {
                Course course = courses.get(courseCode);
                if (course != null) {
                    System.out.println("  - " + course.getCode() + " : " + course.getTitle());
                }
            }
        }
    }

    private Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    private boolean isValidEmail(String email) {
        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        return at > 0 && dot > at + 1 && dot < email.length() - 1;
    }
}

class Student {
    private final String id;
    private final String name;
    private final String email;

    public Student(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email;
    }
}

class Course {
    private final String code;
    private final String title;

    public Course(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return code + " | " + title;
    }
}
