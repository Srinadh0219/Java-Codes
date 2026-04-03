import java.util.*;
class function {
  void fun(){
    System.out.println(1);
  }
 void fun(int a){
  System.out.println(2);
 }
 void fun(int a , int b){
  System.out.println(3);
 }
 void fun(int a, String b){
  System.out.println(4);
 }
 void fun(String a , int b){
  System.out.println(5);
 }
 void fun(int a ,char b , String c){
  System.out.println(6);
 }
}



public class MOverloading{
  public static void main(String args[]){
  function f=new function();
  f.fun();
  f.fun(3);
 f.fun(5,6);
 f.fun(2,"sri");
 f.fun("sri",3);
 f.fun(5,'c',"s");

  }
}