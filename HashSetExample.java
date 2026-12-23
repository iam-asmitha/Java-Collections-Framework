import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<String> departments = new HashSet<>();

        departments.add("CSE");
        departments.add("ECE");
        departments.add("IT");
        departments.add("CSE"); // Duplicate is ignored.

        System.out.println("Unique departments: " + departments);
        System.out.println("Contains CSE? " + departments.contains("CSE"));

        departments.remove("ECE");

        System.out.println("After removal: " + departments);
        System.out.println("Number of unique departments: " + departments.size());
    }
}
