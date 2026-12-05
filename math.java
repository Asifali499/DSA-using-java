import java.util.Scanner;
import static java.lang.Math.sqrt;

public class math {

  static void valueDigit() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
    int n = sc.nextInt();
    while (n != 0) {
      int d = n % 10;
      System.out.println(d);
      n = n / 10;

    }
  }

  static void sumDigit() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
    int n = sc.nextInt();
    int sum = 0;
    while (n != 0) {
      int d = n % 10;
      sum=sum+d;
      // System.out.println(d);
      n = n / 10;

    }
    System.out.println(sum);
  }

  static void countDigit() {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
    int n = sc.nextInt();
    int count = 0;
    while (n != 0) {
      int d = n % 10;
      
      // System.out.println(d);
      n = n / 10;

    }
    System.out.println(count);
  }

static void reverseDigit(){
   Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
  int re = sc.nextInt();
  int rem;
while (re!=0) {
 rem=re%10;
  System.out.println(rem);
  re = re /10;
  
} 
}


static void Plaindrome(){
   Scanner sc = new Scanner(System.in);
    System.out.println("enter the number");
  int real = sc.nextInt();
  int re=real;
  int rem;
  int rev=0;
  
while (re!=0) {
 rem=re%10;
 rev=rev*10+rem;
  System.out.print(rem);
  re = re /10;

 
  
}
if(rev==real){
  System.out.println("palindrome");

} 
else{
  System.out.println("not palindrome");
}
}


static void evenorodd(int num){
  
  if(num%2==0){
    System.out.println("even");
  }
  else{
    System.out.println("odd");
  }

}


static void Prime(int num) {
    boolean isPrime = num > 1;          // 0, 1 and negatives are not prime

    for (int i = 2; i * i <= num; i++) {
        if (num % i == 0) {
            isPrime = false;            // found a divisor
            break;                      // no need to check further
        }
    }

    if (isPrime) {
        System.out.println("prime");
    } else {
        System.out.println("not prime");
    }
}

static void prime1(int num){
  boolean isprime = num>1;

  for(int i=2; i<=sqrt(num); i++){

    if(num%i==0){
      isprime =false;
      break;
    }

  }
  if(isprime){
    System.out.println("prime");
  }else{
    System.out.println("not prime");
  }
}

static boolean takeAllPrime(int a){
   if(a<=1) return false;          // 0, 1 and negatives are not prime
   
    for (int i = 2; i * i <= a; i++) {
        if (a % i == 0) {
            return false;            // found a divisor
                                 // no need to check further
        }
       
     
        // System.out.println(isPrime);
    } 
    
 return true;
}
static void printAllprime(){
  Scanner sc = new Scanner(System.in);
 int n =sc.nextInt();

 for(int i=2; i<=n; i++){
  if(takeAllPrime(i)){
    System.out.println(" "+i);
  }
 }
}



static void gcd(int num, int num2){//num=25 ,num2=100
  //Using Eucdilian algorithm
 
  while(num2 != 0){//loop end after 2nd iteration
     int temp=num2;//inside temp i store num2 100 , temp is 25 
     num2=num%num2;//update num2 :25%100=25  , 100%25=0
     num=temp;//inside num 100 is store , now inside num 25
  }
  System.out.println(num);//last num value is 25
  
  
}


static void lcm(int a ,int b){
 int num=a; 
 int num2=b;
  while(num2 != 0){//loop end after 2nd iteration
     int temp=num2;//inside temp i store num2 100 , temp is 25 
     num2=num%num2;//update num2 :25%100=25  , 100%25=0
     num=temp;//inside num 100 is store , now inside num 25
  }
  System.out.println(num);//last num value is 25
  int lcm = (a*b)/num;
  
  System.out.println(lcm);
}


static void armstromg(int a){
  int org=a;
  int aa =a;
int arms=0;
int digit=0;
while(a!=0){
digit++;
a=a/10;
}
System.out.println(digit);

System.out.println();

  while(aa != 0){
  int rem = aa%10;
  arms = arms + (int)Math.pow(rem, digit);
  aa=aa/10;
}
System.out.println(arms);
if(arms==org){
  System.out.println("arms");
}else{
  System.out.println("not arms");
}

}


static void perfectNumber(int a){
  
  if (a <= 1) {
    System.out.println("not a perfect number");
    return;
}
  int org =a;
  int div=1 ;
  for(int i=2; i*i <= a; i++){
    if(a % i == 0){

      div=div+i;
      if(i != a/i){
          div =div +a/i;
      }
       
    } 

  }
  System.out.println(div);
  if(org==div){
    System.out.println("perfect number");
  }
  else{
    System.out.println("not a per number");
  }

}


static void printall(int a){
if(a<=1){
  System.out.println("dont have any  prime");
}
for(int i=2; i<=a; i++  ){
  
  boolean isprime =true ;
  for(int j=2;  j*j<=i; j++){
    if(i%j==0){
      isprime =false;
      break;
    }

  }
  if(isprime){
    System.out.println(i.length()+" " );
  }

}

}
  public static void main(String[] args) {
    Scanner ap =new Scanner(System.in);
    System.out.println("enter the value of your num");
    // int num =ap.nextInt();
    // int num2 =ap.nextInt();

    int a =ap.nextInt();
    // int b =ap.nextInt();
    

    // valueDigit();
    // countDigit();
    // sumDigit();
    // reverseDigit();
    // Plaindrome();
    // evenorodd(num);
    // Prime(num);
    // prime1(num);
    // gcd(num, num2);
    // lcm(a, b);
    // armstromg(a);
    // perfectNumber (a);
    // takeAllPrime(a);
    // printAllprime();
    printall(a);


    ap.close();

  }

}
