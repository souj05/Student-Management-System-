import java.util.*;
import java.util.stream.Collectors;

/**
 * Business logic layer. Uses a HashMap<Integer, Student> for O(1) lookup by ID,
 * and persists every change through FileStorage.
 */
public class StudentManager {
    private final Map<Integer, Student> students = new HashMap<>();
    private final FileStorage storage;

    public StudentManager(FileStorage storage) {
        this.storage = storage;
        for (Student s : storage.load()) {
            students.put(s.getId(), s);
        }
    }

    public void add(Student s) throws StudentException {
        if (students.containsKey(s.getId())) {
            throw new StudentException("A student with ID " + s.getId() + " already exists.");
        }
        students.put(s.getId(), s);
        persist();
    }

    public void update(int id, String name, Integer age, String course, Double grade)
            throws StudentException {
        Student s = find(id);
        if (name != null)   s.setName(name);
        if (age != null)    s.setAge(age);
        if (course != null) s.setCourse(course);
        if (grade != null)  s.setGrade(grade);
        persist();
    }

    public void delete(int id) throws StudentException {
        find(id);                 // throws if missing
        students.remove(id);
        persist();
    }

    public Student find(int id) throws StudentException {
        Student s = students.get(id);
        if (s == null) {
            throw new StudentException("No student found with ID " + id + ".");
        }
        return s;
    }

    /** All students sorted by ID. */
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>(students.values());
        Collections.sort(list);
        return list;
    }

    /** Case-insensitive partial name search. */
    public List<Student> searchByName(String keyword) {
        String k = keyword.toLowerCase();
        return getAll().stream()
                .filter(s -> s.getName().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    /** All students sorted by grade, highest first. */
    public List<Student> getRankedByGrade() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(Comparator.comparingDouble(Student::getGrade).reversed());
        return list;
    }

    private void persist() {
        storage.save(getAll());
    }
}
