// Maximum difference between increasing elements
// ex a=[7,1,5,4] ==> o/p : 4(5-1)
// TC =O(n2)
import java.util.*;
public class Prob3 {
  
  public static int Solve(int a[]){
    int max=-1;
   
      for(int i=0;i<a.length;i++){
        
        for(int j=i+1;j<a.length;j++){
          int c=a[i];
          int d=a[j];
          if(c<d){
            int cnt=d-c;
           max=Math.max(max , cnt);
          }

        }
      }
      return max;
  }

  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the size of array");
    int n=sc.nextInt();
  int a[]=new int[n];
    System.out.println("Enter the elements");
    for(int i=0;i<n;i++){
      a[i]=sc.nextInt();
    }
    int result=Solve(a);
    System.out.println("the maximum difference b/w increasing elements : "+ result);
  }
}
