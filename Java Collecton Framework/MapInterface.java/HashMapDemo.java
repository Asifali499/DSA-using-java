import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Asif");
        students.put(102, "Ali");
        students.put(103, "Rahul");

        System.out.println(students);

        System.out.println("Student with ID 101: " + students.get(101));

        // Traversing
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(
                "Key = " + entry.getKey() +
                ", Value = " + entry.getValue()
            );
        }
    }
}