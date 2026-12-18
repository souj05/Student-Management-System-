import java.util.List;
import java.util.Scanner;

/**
 * Console UI: menu loop + validated input helpers.
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final String HEADER =
            "+-------+----------------------+-----+-----------------+--------+\n" +
            "| ID    | Name                 | Age | Course          | Grade  |\n" +
            "+-------+----------------------+-----+-----------------+--------+";
    private static final String FOOTER =
            "+-------+----------------------+-----+-----------------+--------+";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager(new FileStorage("students.csv"));
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 0, 7);
            try {
                switch (choice) {
                    case 1 -> addStudent(manager);
                    case 2 -> updateStudent(manager);
                    case 3 -> deleteStudent(manager);
                    case 4 -> printTable(manager.getAll());
                    case 5 -> viewOne(manager);
                    case 6 -> printTable(manager.searchByName(readText("Name keyword: ")));
                    case 7 -> printTable(manager.getRankedByGrade());
                    case 0 -> running = false;
                }
            } catch (StudentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    // ---------- Actions ----------
    private static void addStudent(StudentManager m) throws StudentException {
        int id = readInt("ID: ", 1, Integer.MAX_VALUE);
        String name = readText("Name: ");
        int age = readInt("Age: ", 3, 100);
        String course = readText("Course: ");
        double grade = readDouble("Grade (0-100): ", 0, 100);
        m.add(new Student(id, name, age, course, grade));
        System.out.println("Student added.");
    }

    private static void updateStudent(StudentManager m) throws StudentException {
        int id = readInt("ID to update: ", 1, Integer.MAX_VALUE);
        Student s = m.find(id);
        System.out.println("Current: " + s);
        System.out.println("(Press Enter to keep the current value)");

        String name = readOptional("New name: ");
        String ageStr = readOptional("New age: ");
        String course = readOptional("New course: ");
        String gradeStr = readOptional("New grade: ");

        Integer age = null;
        Double grade = null;
        try {
            if (ageStr != null) age = Integer.parseInt(ageStr);
            if (gradeStr != null) grade = Double.parseDouble(gradeStr);
        } catch (NumberFormatException e) {
            throw new StudentException("Age and grade must be numbers. Nothing was changed.");
        }
        if ((age != null && (age < 3 || age > 100)) ||
            (grade != null && (grade < 0 || grade > 100))) {
            throw new StudentException("Value out of range. Nothing was changed.");
        }
        m.update(id, name, age, course, grade);
        System.out.println("Student updated.");
    }

    private static void deleteStudent(StudentManager m) throws StudentException {
        int id = readInt("ID to delete: ", 1, Integer.MAX_VALUE);
        Student s = m.find(id);
        System.out.println(s);
        String confirm = readText("Delete this student? (y/n): ");
        if (confirm.equalsIgnoreCase("y")) {
            m.delete(id);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static void viewOne(StudentManager m) throws StudentException {
        int id = readInt("ID: ", 1, Integer.MAX_VALUE);
        printTable(List.of(m.find(id)));
    }

    // ---------- Display ----------
    private static void printMenu() {
        System.out.println("\n===== STUDENT RECORD MANAGEMENT =====");
        System.out.println("1. Add student");
        System.out.println("2. Update student");
        System.out.println("3. Delete student");
        System.out.println("4. View all students");
        System.out.println("5. View student by ID");
        System.out.println("6. Search by name");
        System.out.println("7. Rank by grade");
        System.out.println("0. Exit");
    }

    private static void printTable(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println(HEADER);
        list.forEach(System.out::println);
        System.out.println(FOOTER);
        System.out.println(list.size() + " record(s).");
    }

    // ---------- Input helpers (re-prompt until valid) ----------
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.println("Enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.println("Enter a value between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(",", " ");  // commas would break the CSV
            if (!s.isEmpty()) return s;
            System.out.println("Input cannot be empty.");
        }
    }

    /** Returns null if the user just presses Enter. */
    private static String readOptional(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim().replace(",", " ");
        return s.isEmpty() ? null : s;
    }
}
