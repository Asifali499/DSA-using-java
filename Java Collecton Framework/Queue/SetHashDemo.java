import java.util.*;

public class SetHashDemo {
  public static void main(String[] args) {



HashSet<Student> set = new HashSet<>();

Student sd = new Student(1, "Asif");
Student sd0 = new Student(1, "Asif");
Student sd1 = new Student(2, "AsifA");
Student sd2 = new Student(3, "AsifB");
Student sd3 = new Student(4, "AsifC");

   System.out.println(set.add(sd));


set.add(sd0);
set.add(sd1);
set.add(sd2);
set.add(sd3);


System.out.println(set);

// Set<Integer> st = new HashSet<>(); //order not preserve
// Set<Integer> st1 = new HashSet<>(); //so we will use LinkedHashSet

// st.add(10);
// st.add(40);
// st.add(30);
// st.add(11);
// st.add(20);


// st1.add(10);
// st1.add(40);
// st1.add(30);
// st1.add(19);
// st1.add(20);

// System.out.println(st1);
// System.out.println(st);


// System.out.println(st.retainAll(st1));
// System.out.println(st);


// //LinkedHashSet follows the order

// Set<Integer> lhs = new LinkedHashSet<>();
// lhs.add(444);
// lhs.add(19);
// lhs.add(19);
// lhs.add(191);
// lhs.add(191);
// lhs.add(192);

// System.out.println(lhs);


// //TreeSet sort the element in ascending order

// Set<Integer> Ts = new TreeSet<>();
// Ts.add(444);
// Ts.add(19);
// Ts.add(19);
// Ts.add(191);
// Ts.add(191);
// Ts.add(192);

// System.out.println(Ts);



// //sort the order in Descending oreder
// Set<Integer> rt = new TreeSet<>(Collections.reverseOrder());

// rt.add(10);
// rt.add(40);
// rt.add(30);
// rt.add(10);
// rt.add(20);

// System.out.println(rt);


  }
}
