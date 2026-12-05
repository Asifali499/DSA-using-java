import java.util.Scanner;

public class Array {

  public static void main(String[] args) {
    Scanner asif = new Scanner(System.in);
     
    // one dimensional array



    // int sum=1;
     
    // int arra[] = {10,2,30,4,15,9};
    // int min=arra[0];
    // System.out.println(arra.length);
    // for(int i=0; i<arra.length; i++){
       
        
    //     if(min>arra[i]){
    //       min=arra[i];
    //     }

       
      // System.out.println(arra[i]);
      // int  value = arra[i];
      // sum = sum*arra[i];
    // }
    // System.out.println(min);
    // System.out.println(sum);
    
//declaration
// int n;

// System.out.println("enter the value of n");
// n = asif.nextInt();
// int arr[] = new int[n];
// System.out.println("enter the arr components");


// for(int i=0; i<n; i++){
//   arr[i] = asif.nextInt();
//   // System.out.println("value of index "+i+"is"+arr[i]);

// }
 

// for(int i=0; i<n; i++ ){
//   System.out.println("sout val of index "+i+"is"+arr[i]);
// }

//Allcation

// arr = new int[5];

// initialization
// int arr2[] = {100,20,30,40,5,4,44};

// System.out.println(arr2.length);

// for(int val :arr2){
//   System.out.println(val);
// }

// for(int i=0; i<=arr2.length; i++){
//   System.out.println(arr2[i]);

// }




//2 dimensional array
// int r;
// int c;
// r=asif.nextInt();
// c=asif.nextInt();
// int arrT[][]=new int[r][c];


// for(int i=0; i<r; i++){
//   for(int j=0; j<c; j++){
//     arrT[i][j]=asif.nextInt();
//   }

// }
// System.out.println();

// for(int i=0; i<r; i++){
//   for(int j=0; j<c; j++){
//     System.out.print(arrT[i][j]+" ");
//     //  arrT[r][c]=asif.nextInt();
//   }
//   System.out.println();

// }


// int arry[][] ={
//   {10,20,30},
//   {1,2,3,4,5},
//   {9,8,7,4,3,4},
//   {1,2,3},
//   {1,2}
// };

// for(int i=0; i<arry.length; i++){
//   int  c = arry[i].length;
//   for(int j=0; j<c; j++){
//     System.out.print(arry[i][j]+" ");
//   }
//   System.out.println();
// }


// 2D array n number of rows and n number of columns
System.out.println("enter the value of row");
int r =asif.nextInt();
int ary[][] = new int[r][];

for(int i=0; i<r; i++){
  // int c =ary[i].length;

  System.out.println("enter the value of column for row"+i);
    int c = asif.nextInt();
  ary[i]=new int[c];
   for(int j=0; j<c; j++){

    
    ary[i][j] =asif.nextInt();
   }
}
int max=0;
int min=ary[0][0];
int sum=0;
for(int i=0; i<ary.length; i++){
  for(int j=0; j<ary[i].length; j++){
System.out.print(ary[i][j]+" ");
if(ary[i][j]>max){
max=ary[i][j];
}
if(min>ary[i][j]){
  min=ary[i][j];
}
sum=sum+ary[i][j];
  }
  System.out.println();
}
System.out.println("sum"+sum);
System.out.println("max"+max);
System.out.println("min"+min);




  }
}
