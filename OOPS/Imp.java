
import java.util.*;

class Parent{
  String name="Ram";
  int num=1567;

  public static void display(){
    System.out.println("Parent");
  }

}
 class Child extends Parent{
  String name="sri";
  int num=123;
 

  public static void display(){
    System.out.println("Child");
  }
}

public class Imp {
  public static void main(String args[]){
    // Name and Num are same in Parent and Child and display method same in Parent and child but 

    Parent p =new Child(); // Here left side Parent access Variables in Parent class , Right side Child class will access methods .. but methods should present in both parent and child

    System.out.println(p.name);  
    System.out.println(p.num);
    p.display();
 
// without using static before methods of Display in both parent and child then varaiables accessd by parent and methods accessed by child 


  
}
}



