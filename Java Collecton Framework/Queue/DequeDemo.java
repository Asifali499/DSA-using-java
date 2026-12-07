import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {
  public static void main(String[] args) {
    

    Deque<Integer> dq = new LinkedList<>();
   
    dq.addFirst(10);
    dq.offerLast(90);//10,90
    dq.offerFirst(5);//5,10,90
    dq.offer(99);//5,10,90,99
    dq.add(100);
    dq.addFirst(1);

    System.out.println(dq);
System.out.println(+dq.poll()+" "+
    +dq.pollFirst()+"       "
    +dq.pollLast());

    System.out.println(dq.size());
    


  }
  
}
