import java.util.Scanner;
public class method {
   void table2(int n){
    for(int i=1; i<=10; i++){
       System.out.println(n + " x " + i + " = " + (n * i));
    }
  }
   static  void table(int n){
    for(int i=1; i<=10; i++){
       System.out.println(n + " x " + 2*i + " = " + (n * (2*i)));
    }
  }
 static  void sum(int n ,int m){
    
       System.out.println(n + m);
    
  }
  // Method overloading
   static  void sum(int n ,int m, int o){
    
       System.out.println(n + m + o);

   }
    static  void callbyvalue(int num){
num=num*10;
System.out.println("inside function"+num);
    
  }

//Call by value

   public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
    //  int n = sc.nextInt();
    //  int m = sc.nextInt();
    //  method obj = new method();
    // obj.table2(n);

    // System.out.println();
    // table(n);


    int m = sc.nextInt();

    // wrong method
  //   void  sum(int n ,int m){
    
  //      System.out.println(n + m);
    
  // }
    // sum(n , m );
    // int o = sc.nextInt();
    // sum(n , m , o);
    int num = sc.nextInt();
    callbyvalue(num);
    System.out.println("inside main"+num);
  }
}
 