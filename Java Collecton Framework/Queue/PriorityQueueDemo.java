import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
  public static void main(String[] args) {
    
Queue<Integer> pq = new PriorityQueue<>();

// pq.add(40);
// pq.add(43);
// pq.add(42);
// pq.add(4);
// pq.add(41);
// pq.add(400);
// System.out.println(pq);


//using offer 
pq.offer(40);
pq.offer(43);
pq.offer(42);
pq.offer(4);
pq.offer(41);
pq.offer(400);
System.out.println(pq);


  }
}
