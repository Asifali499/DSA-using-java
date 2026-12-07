
import java.util.Queue;
import java.util.LinkedList;
import java.util.*;

public class queueDemo {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(10);//it return false if the task is not successfull and return true if successfull
        q.offer(20);
        q.offer(30);
        q.add(40);//it throw exception if the task is not successfull and return true if successfull

        q.offer(50);
       
        

        System.out.println(q);

        System.out.println(q.peek()); // 10

        System.out.println(q.poll()); // removes 10

        System.out.println(q);

    }
}