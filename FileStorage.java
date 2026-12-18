import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all file I/O. Records are stored as CSV, one student per line.
 */
public class FileStorage {
    private final String filePath;

    public FileStorage(String filePath) {
        this.filePath = filePath;
    }

    public List<Student> load() {
        List<Student> list = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return list;   // first run: nothing to load
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    list.add(Student.fromCsv(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping corrupt line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return list;
    }

    public void save(List<Student> students) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filePath)))) {
            for (Student s : students) {
                pw.println(s.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
