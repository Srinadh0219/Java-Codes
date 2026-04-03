// a={0,1,3,1,1,6,7,1,0,1} o/p=5  max length of k ones in an array from index (4 - 8)



import java.util.*;

public class Max_Ones {
  public static void main(String args[]){
    int a[]={0,1,3,1,1,6,7,1,0,1};
    int l=0;
    int sum=0;
    int n=a.length;
    int k=2;
  int ans=0;
  int temp=0;

  for (int r = 0; r < n; r++) {
    if (a[r] == 1) {
      temp++;
    }

    while (temp > k) {
      if (a[l] == 1) {
        temp--;
      }
      l++;
    }

    ans = Math.max(ans, r - l + 1);

  }
    
    System.out.println("The max Distance of K Ones are : " + ans);
  }
}
