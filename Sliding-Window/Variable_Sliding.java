// In a Bus the max weight it will lift is 10Kg so how many members can be in bus at a time 
// o/p= (1,5),(7,2) so 2 is output


public class Variable_Sliding {
  public static void main(String args[]){
    int nums[]={1,5,7,2,9 };
    int k=10;
    int l=0;

   int n=nums.length;
  int sum=0 , ans=0;
    for(int r=0;r<n;r++){
    sum+=nums[r];
  
    while(sum>k){
      sum-=nums[l];
      l++;
    }
    ans=Math.max(ans,r-l+1);
    }
    System.out.println(ans);

  }
}
