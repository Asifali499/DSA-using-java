// package Java Collecton Framework;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayLIst {
  public static void main(String[] args) {
    ArrayList<Integer> list =new ArrayList<>();
    ArrayList<Integer> list1 =new ArrayList<>();

    list.add(19);
    list.add(12);
    list.add(14);
    list.add(13);
    System.out.println(list);
    list.add(3);
    list.add(13);
    System.out.println(list);
   list.remove(3);
   System.out.println(list);


   //list 1
   list1.add(99);
   list1.add(999);
   list1.add(9999);
   list1.add(99999);


   list.add(00);
   list.add(1);
   System.out.println("list 1 \t"+list1);


   //merge list and list1

   list.addAll(list1);
   list.add(5);
   System.out.println("merge list\t"+list);

  }
  
}
