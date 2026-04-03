import java.util.*;

public class Prob5_1 {
  public static void main(String args[]){
    int a[]={17,18,5,4,6,1};
    int n=a.length;
    
    for(int i=0;i<n;i++){
      int rightmax=-1;
      for(int j=i+1;j<n;j++){
        rightmax=Math.max(a[j],rightmax);
      }
      a[i]=rightmax;
    }
    for(int i=0;i<n;i++){
      System.out.println(a[i]);
    }
  }
}
