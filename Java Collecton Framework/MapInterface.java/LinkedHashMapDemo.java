import java.util.*;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> students = new LinkedHashMap<>();

        students.put(101, "Asif");
        students.put(102, "Ali");
        students.put(103, "Rahul");

        System.out.println(students);
    }
}