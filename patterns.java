import java.util.Scanner;

public class patterns {

  static void pattern1(int n) {
    for (int i = 0; i < n; i++) {

      for (int j = 0; j < n + 2; j++) {
        System.out.print("*");
      }

      System.out.println();
    }
  }

  static void pattern2(int n) {
    for (int i = 0; i < n; i++) {
      for (int j = 0; j <= i; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }

  static void pattern3(int n) {
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < (n - 1) - i; j++) {
        System.out.print(" ");
      }
      for (int j = 0; j < n; j++) {
        System.out.print("*");

      }
      System.out.println();
    }
  }

  static void pattern4(int n) {

    for (int i = 0; i < n; i++) {
      char ch = 'A';
      for (int j = 0; j < n - i; j++) {
        System.out.print(ch + " ");
        ch++;

      }
      // ch=ch+1;
      System.out.println();
    }
  }

  static void pattern5(int n) {

    for (int i = 0; i < n; i++) {
      // char ch ='A';
      for (int j = 1; j < n - i; j++) {
        System.out.print("  ");
      }
      for (int j = 0; j < 2 * i + 1; j++) {
        System.out.print("* ");
        // ch++;

      }
      // ch=ch+1;
      System.out.println();
    }
  }

  static void pattern6(int n) {

    for (int i = 0; i < n; i++) {
      // char ch ='A';
      for (int j = 0; j < i; j++) {
        System.out.print("  ");
      }
      for (int j = 0; j < (2 * n - 1) - 2 * i; j++) {
        System.out.print("* ");
        // ch++;

      }
      // ch=ch+1;
      System.out.println();
    }
  }

  static void pattern7(int n) {

    for (int i = 0; i < n; i++) {

      for (int j = 0; j < n; j++) {
        if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
          System.out.print("* ");
        } else {
          System.out.print("  ");
        }

      }

      System.out.println();
    }
  }

  static void pattern8(int n) {

    for (int i = 0; i < n; i++) {

      for (int j = 0; j <=i; j++) {
        if(i==1|| i==n-1 || j==0 ||j==i){
System.out.print("*");
      }
   
      else{
        System.out.print(" ");
      }
       }

      System.out.println();
    }
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    // pattern1(n);
    // pattern2(n);
    // pattern3(n);
    // System.out.println();
    // pattern4(n);
    // System.out.println();
    // pattern5(n);
    System.out.println();
    pattern6(n);
    System.out.println();
    pattern7(n);
    System.out.println();
    pattern8(n);

    sc.close();
  }
}