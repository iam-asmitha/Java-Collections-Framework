import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Asmitha");
        students.add("Priya");
        students.add("Kaviya");
        students.add("Priya"); // ArrayList allows duplicates.

        System.out.println("Original list: " + students);
        System.out.println("First student: " + students.get(0));

        students.set(1, "Divya");
        students.remove("Kaviya");

        System.out.println("Updated list: " + students);
        System.out.println("Total entries: " + students.size());
        System.out.println("Contains Asmitha? " + students.contains("Asmitha"));
    }
}
