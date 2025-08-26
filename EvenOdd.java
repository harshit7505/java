
import java.util.*;
class EvenOdd {
    int num;
    void calculate(int num){
        if(num%2==0){   
            System.out.println("even number");
        }
        else{
            System.out.println("odd number");
        }
      

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EvenOdd x = new EvenOdd();
        x.num = sc.nextInt();
        x.calculate(x.num);
    
    }
}
