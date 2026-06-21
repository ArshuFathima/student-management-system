/**
 * Represents a single student record.
 * Implements Serializable-style plain data + simple CSV conversion
 * so records can be saved to and loaded from a text file.
 */
public class Student {
    private int id;
    private String name;
    private int age;
    private String department;
    private double gpa;

    public Student(int id, String name, int age, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.gpa = gpa;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getGpa() { return gpa; }

    // --- Setters (used for the "update record" feature) ---
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    /**
     * Converts this student to a single CSV line for file storage.
     * Format: id,name,age,department,gpa
     */
    public String toCsv() {
        return id + "," + name + "," + age + "," + department + "," + gpa;
    }

    /**
     * Rebuilds a Student object from a CSV line previously written by toCsv().
     */
    public static Student fromCsv(String line) {
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        int age = Integer.parseInt(parts[2].trim());
        String department = parts[3].trim();
        double gpa = Double.parseDouble(parts[4].trim());
        return new Student(id, name, age, department, gpa);
    }

    /**
     * Formatted single-line summary used when printing tables to the console.
     */
    @Override
    public String toString() {
        return String.format("%-6d %-20s %-5d %-15s %-5.2f", id, name, age, department, gpa);
    }
}