import java.util.*;

 class Car{
  String name;
  int speed;
  int price;

  // Constructor  -- when we assign new Car(values ) then constructor will directly 

  public Car(String nm,int s,int p){  // here nm = BMW ,s=120 , price =15 
      System.out.println("Hi iam in Constructor , iam only print first"); // constructor only print first
     
      this. name =nm; // refers to Car name
      // we use car(String name,spedd,price ) and directly use this.name = name 
      this.speed = s;
      this.price = p;
  }
  void display(){
    System.out.println("Name of Car :" + name + " Speed of Car :" + speed + " Price of Car: " + price);
   


  }

}

public class Constructor {
  public static void main(String args[]){
    Car c1=new Car("BMW",120,15);
   c1.display(); 
   Car c2 = new Car("Supra", 150 , 20);  
   c2.display();
  }
}
