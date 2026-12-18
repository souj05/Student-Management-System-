/**
 * Model class (OOP: encapsulation). Represents one student record.
 */
public class Student implements Comparable<Student> {
    private final int id;          // unique, never changes
    private String name;
    private int age;
    private String course;
    private double grade;          // 0 - 100

    public Student(int id, String name, int age, String course, double grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.grade = grade;
    }

    // ---- Getters / Setters ----
    public int getId()          { return id; }
    public String getName()     { return name; }
    public int getAge()         { return age; }
    public String getCourse()   { return course; }
    public double getGrade()    { return grade; }

    public void setName(String name)     { this.name = name; }
    public void setAge(int age)          { this.age = age; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade(double grade)   { this.grade = grade; }

    // ---- File handling helpers (CSV) ----
    public String toCsv() {
        return id + "," + name + "," + age + "," + course + "," + grade;
    }

    public static Student fromCsv(String line) {
        String[] p = line.split(",");
        if (p.length != 5) {
            throw new IllegalArgumentException("Bad record: " + line);
        }
        return new Student(Integer.parseInt(p[0].trim()), p[1].trim(),
                Integer.parseInt(p[2].trim()), p[3].trim(),
                Double.parseDouble(p[4].trim()));
    }

    // Natural ordering: by ID (used by Collections.sort)
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("| %-5d | %-20s | %-3d | %-15s | %6.2f |",
                id, name, age, course, grade);
    }
}
