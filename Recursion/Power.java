import java.util.*;
public class Power{
  public static int pop(int x,int n){
   if(n==0){
    return 1;
   }
   return x  * power(x,n-1);
  }
  public static void main(String a[]){
   pop(2,5);
  }
}
