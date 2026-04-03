// Highest element at rigth and replace it with highest rigth side element
// Test Case:[17,18,5,4,6,1]    o/p :[18,6,6,6,1,-1]   last elemt is -1 



import java.util.*;

public class Prob5 {
    public static void main(String args[]) {
        int a[] = {17, 18, 5, 4, 6, 1};
        int n = a.length;
      int rightmax=-1;

      for(int i=n-1;i>=0;i--){
        int prev=a[i];
        a[i]=rightmax;
       rightmax=Math.max(prev,rightmax);
      }
      for(int i=0;i<n;i++){
        System.out.println(a[i]);
      }
        }
    }

