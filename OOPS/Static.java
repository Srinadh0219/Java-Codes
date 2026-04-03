import java.util.*;
// For an static we cant create object for it 
class Student{
  static int cnt=0;   // int is static so we can't create object for it
  int bnt=0;
  static void display(){
    System.out.println(bnt);  // we can't access non-static variables in static method
  }
 
}

public class Static {
  public static void main(String args[]){
    Student a = new Student();
   Student b = new Student();
   Student.cnt++;  //  now cnt store in Student so it will 0 -> 1 
   Student.cnt++; // 1 -> 2 
   a.bnt++; // bnt store in object a so 0 -> 1
   b.bnt++; // bnt store in object b so 0 -> 1
   System.out.println(a.cnt +" "+ a.bnt);
   System.out.println(b.cnt +" "+ b.bnt);
 Student.display();
  }
}
