// a= (2,5,4,7,9) then if k=3 we check the sorted 


import java.util.*;

public class MinScore {
  public static void main(String args[]){
    int nums[]={2,5,4,7,9};
    int n=nums.length;
    int k=3;
    int ans=Integer.MAX_VALUE;
    Arrays.sort(nums);
   
    for(int i=0;i<n-k+1;i++){
      int j=i+k-1;
      int temp=nums[j]-nums[i];
      ans=Math.min(temp,ans);
    }
    System.out.println(ans);

  }
}
