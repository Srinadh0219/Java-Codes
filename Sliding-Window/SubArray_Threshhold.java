//Number of SubArrays of Size k and Average Greater than or equal to ThreshHold

public class SubArray_Threshhold {
  public static void main(String args[]){
    int temp[]={1,2,3,8,5,6};
    int n=temp.length;
    int ThreshHold=7;
    int k=3;
   int ans=0;
    for(int i=0;i<=n-k;i++){
      int Sum=0;
    int j = i+k-1;
    for(int z=i;z<=j;z++){
    Sum +=temp[z];
    }
    if(Sum>ThreshHold){
   ans++;
    }
    }
    System.out.println(ans);
  }
}
