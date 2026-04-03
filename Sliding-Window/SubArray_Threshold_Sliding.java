//Number of SubArrays of Size k and Average Greater than or equal to ThreshHold

public class SubArray_Threshold_Sliding {
  public static void main(String args[]){
    int nums[]={ 2,2,2,2,5,5,5,8};
    int n=nums.length;
    int l=0;
    int k=3;
    int thresh=4;
    int sum=0;
    int ans=0;
  for(int r=0;r<n;r++){
    sum+=nums[r];


    if(r-l == k){
      sum-=nums[l];
       l++;
    }
    if(r-l+1==k){
    if(sum/k>= thresh){
        ans++;
    }
    }
  }
  System.out.println("NUmber of SubArrays are : " + ans );
  }
}
