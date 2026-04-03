import java.util.*;
// Private keyword accessed by gettter Method

 class Employee{
  private String name="Srinadh";

  // Getter
 public  void getName(){
    System.out.println(name);
  }

  // Setter
  public void setName(String Nname){
    name =Nname;
  }
}

public class Encapsul {
  public static void main(String args[]){
   Employee e = new Employee();
   e.setName("Ram");
  e.getName();
 
  }

  
}
