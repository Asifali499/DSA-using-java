import java.util.*;


public class Stack {

  public static void main(String[] args) {

    Deque<Integer> stack = new ArrayDeque<>();
    stack.push(104);
    stack.push(103);
    stack.push(102);
    stack.push(101);
    stack.push(100);
    stack.push(100);

    System.out.println(stack);

    System.out.println(stack.pop());

    


  }
  
}
