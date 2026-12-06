import java.util.Collections;
import java.util.LinkedList;
import java.util.Vector;
import java.util.*;

public class VectorDemo{

  public static void main(String[] args) {
    Vector<Integer> v = new Vector<>();

    v.add(150);
    v.add(110);
    v.add(120);
    v.add(130);
    v.add(140);
    System.out.println(v);

    System.out.println(v.get(1));

    v.remove(1);
    System.out.println("After removing"+v);


     Vector<Integer> list =new Vector<>();
    Vector<Integer> list1 =new Vector<>();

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

   list.add(000);
   list.removeAll(list1);
    System.out.println("remove list1 from list\t"+list);

    Iterator<Integer> it = list.iterator();
    while(it.hasNext()){
      System.out.println("Element is: "+it.next());
    }

    
   Vector<Integer> list3 = new Vector<>();
    list3.add(11);
    list3.add(113);
    list3.add(133);
    list3.add(13);
    list3.add(14);
  System.out.println(list3.get(2));
  System.out.println("before"+list3);
  list3.set(2, 100);
  System.out.println("After"+list3);
  Object[] arr = list3.toArray();
  for(Object obj: arr){
    System.out.println(obj);
  }
  System.out.println(list3.contains(1300));

System.out.println(list);
Collections.sort(list);
System.out.println("After sorting\t"+list);




  }

}