import java.util.*;

public class labsheet1 {
  String name;
  int age;
  void display(String name, int age){
    if(name.length()<50 && age<120){
        System.out.println(" Hello " + name + " you are " + age + " year old ." );
    }
    else{
        System.out.println("invailed");
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    labsheet1 x = new labsheet1();
    x.name = sc.nextLine();
    x.age = sc.nextInt();
    x.display(x.name, x.age);
  }
}
