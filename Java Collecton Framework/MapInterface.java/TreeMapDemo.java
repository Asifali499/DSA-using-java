import java.util.*;

public class TreeMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> students = new TreeMap<>();

        students.put(103, "Rahul");
        students.put(101, "Asif");
        students.put(102, "Ali");

        System.out.println(students);
    }
}