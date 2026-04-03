// Maximum difference between increasing elements
// ex a=[7,1,5,4] ==> o/p : 4(5-1)
// TC = O(n)
import java.util.*;
public class Prob3_2 {
  public static void main(String args[]){
    int a[]={7,1,5,4};
  
    int max=-1;
    int val;
    int  leftmin=a[0];
    for(int i=1;i<a.length;i++){
     
      val=a[i];
      if(leftmin<val){
        max=Math.max(max,val-leftmin);
      }
      leftmin=Math.min(leftmin,val);
    }
    System.out.println("Max difference between increasing elements : "+ max);
  }
}
