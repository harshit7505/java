import java.util.*;
class largest_intger {
   void calculate(int a,int b,int c){
    if(a>b && a>c){
        System.out.println("a is largest integer");
    }
    else if(b>a && b>c){
        System.out.println("b is largest integer");
    }
    else{
        System.out.println("c is largest integer");
    }
   }
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       largest_intger A = new largest_intger();
       System.out.println("Enter three integers:");
       int a = sc.nextInt();
       int b = sc.nextInt();
       int c = sc.nextInt();
       A.calculate(a, b, c);
   }
}