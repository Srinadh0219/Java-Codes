

import java.util.*;

class Owner{
  String Ownername="Ram";
  int num=1567;

}
 class Car extends Owner{
  String name;
  int speed;
  int price;

  public Car(String name,int speed,int price){  
     
      this. name =name; 
      this.speed = speed;
      this.price = price;
  }
  void display(){
    System.out.println("Name of Car :" + name + " Speed of Car :" + speed + " Price of Car: " + price);
  }
}

class Xerox extends Owner{
  String ShopName;
  int price;
  int rent;

  public Xerox(String ShopName , int price ,int rent){
    this.ShopName=ShopName;
    this.price=price;
    this.rent=rent;
  }
  public void display(){
    System.out.println(ShopName);
    System.out.println(rent);
    
    System.out.println(price);
    
    
  }
}

public class inherit {
  public static void main(String args[]){
    Car c1=new Car("BMW",120,15);
 System.out.println(c1.Ownername);
   Xerox x1=new Xerox("Sri",1000,2000);
   System.out.println(x1.num);
 

  
}
}

