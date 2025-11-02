import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class StudentListApp {

    private static double promptValidGpa(Scanner sc) {
        while (true) {
            System.out.print("Enter GPA (0.0 - 4.0): ");
            if (sc.hasNextDouble()) {
                double g = sc.nextDouble();
                sc.nextLine(); // consume end of line
                if (g >= 0.0 && g <= 4.0) {
                    return g;
                } else {
                    System.out.println("GPA must be between 0.0 and 4.0. Try again.");
                }
            } else {
                String bad = sc.next();
                System.out.println("'" + bad + "' is not a valid number. Try again.");
            }
        }
    }

    private static String promptNonEmpty(Scanner sc, String label) {
        while (true) {
            System.out.print("Enter " + label + ": ");
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println(label + " cannot be empty. Try again.");
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // consistent decimal format
        LinkedList<Student> students = new LinkedList<>();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== Module 8: Student LinkedList Builder ===");

            boolean keepGoing = true;
            while (keepGoing) {
                String name = promptNonEmpty(sc, "student name");
                String address = promptNonEmpty(sc, "student address");
                double gpa = promptValidGpa(sc);

                students.add(new Student(name, address, gpa));

                System.out.print("Add another student? (y/n): ");
                String ans = sc.nextLine().trim().toLowerCase();
                keepGoing = ans.startsWith("y");
            }
        }

        // sort by name ascending (case insensitive)
        students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));

        // write to a plain text file
        List<String> lines = new LinkedList<>();
        lines.add("=== Students (sorted by name) ===");
        for (Student s : students) {
            lines.add(s.toString());
        }

        try {
            Files.write(Path.of("students_sorted.txt"), lines);
            System.out.println("Wrote " + students.size() + " record(s) to students_sorted.txt");
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }
}