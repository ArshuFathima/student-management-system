import java.io.*;
import java.util.*;

/**
 * Handles all storage and CRUD operations for Student records.
 * Backed by an in-memory ArrayList, persisted to a CSV file on disk
 * so data survives between program runs.
 */
public class StudentDatabase {
    private final List<Student> students;
    private final String filePath;

    public StudentDatabase(String filePath) {
        this.filePath = filePath;
        this.students = new ArrayList<>();
        loadFromFile();
    }

    /** Adds a new student and immediately persists the change. */
    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
    }

    /** Returns true if a record with this ID was found and removed. */
    public boolean deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) saveToFile();
        return removed;
    }

    /** Finds a student by ID, or null if not found. */
    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    /** Case-insensitive partial-match search by name. */
    public List<Student> findByName(String query) {
        List<Student> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(lowerQuery)) {
                results.add(s);
            }
        }
        return results;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    /** Generates the next available ID (max existing ID + 1, or 1 if empty). */
    public int getNextId() {
        int max = 0;
        for (Student s : students) {
            if (s.getId() > max) max = s.getId();
        }
        return max + 1;
    }

    /** Persists the entire in-memory list to the CSV file, overwriting old contents. */
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (Student s : students) {
                writer.println(s.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    /** Loads existing records from the CSV file at startup, if the file exists. */
    private void loadFromFile() {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCsv(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}