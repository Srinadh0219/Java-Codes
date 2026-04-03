// Method Overriding means when we inhert the same method with same name ,parameters , order from parent to child and we call that method then child method only respond  ( in parent and Child Same method is there )

class Owner{
 void fun() {  // Parent Method
  System.out.println(2);
 }
}
 class Car extends Owner{

 @Override  // it tells that below Method override from Parent

 public  void fun(){   // Child method
    System.out.println(1);
   }
  
}

public class MOverride {
  public static void main(String args[]){
    Car c1 = new Car();
   c1.fun();
  }
}
