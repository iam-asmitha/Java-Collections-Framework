import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Asmitha");
        students.put(102, "Priya");
        students.put(103, "Kaviya");

        System.out.println("Student with ID 101: " + students.get(101));

        // Adding an existing key updates its value.
        students.put(102, "Divya");

        System.out.println("All student records:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey()
                    + ", Name: " + entry.getValue());
        }

        System.out.println("Contains ID 103? " + students.containsKey(103));

        students.remove(103);
        System.out.println("Records after deletion: " + students);
    }
}
