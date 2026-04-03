import java.util.*;

public class Pallindrome {
  public static void main(String args[]){
   
    int num=1234321;
    String s=String.valueOf(num);
    StringBuilder sb=new StringBuilder();
   sb.append(s);
    String c=sb.reverse().toString();
    if(s.equals(c)){
      System.out.println("Pallindrome");
    }
    else{
      System.out.println("Not a pallindrome");
    }
  }
}
