/**
 * Represents one student record.
 */
public class Student {
    private final int id;
    private String name;
    private String department;
    private int year;

    public Student(int id, String name, String department, int year) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Department: " + department
                + " | Year: " + year;
    }
}
