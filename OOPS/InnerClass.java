import java.util.*;

class student{
  String name="Ram";
    class person{
      String name="Sri";
    }
}

public class InnerClass {
  public static void main(String args[]){
    student s1=new student();
    System.out.println(s1.name);
    student.person p=s1. new person();
    System.out.println(p.name);
  }
}
