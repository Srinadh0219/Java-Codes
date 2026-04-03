// i/p =11 then o/p:7
// i/p=7 then o/p=11

import java.util.*;

public class Puzzle {

  public static void fun(int a){
     int b=11+7-a;
     System.out.println(b);
  }
  public static void main(String args[]){
    fun(11);
    fun(7);
  }
}
