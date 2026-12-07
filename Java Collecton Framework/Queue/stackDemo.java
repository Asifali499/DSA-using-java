import java.util.*;
public class stackDemo {
  public static void main(String[] args) {
    
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(115);
stack.push(14);
stack.push(13);
stack.push(12);
System.out.println(stack);
stack.pop();

System.out.println(stack);

  }
}
