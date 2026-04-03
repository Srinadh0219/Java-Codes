import java.util.*;

public class ProductArray {
  public static void main(String args[]) {
    int nums[] = { 1, 2, 3, 4 };
    System.out.println(Arrays.toString(ProductArray(nums)));
  }

  public static int[] ProductArray( int[] nums){
   
    int n = nums.length;
    int ans[] = new int[n];
    int ProdL = 1;
    int ProdR = 1;

    for (int i = n-1; i >= 0; i--) {
      ans[i] = ProdR;
      ProdR = ProdR * nums[i];
    }  
    for (int i = 0; i < n; i++) {
      ans[i] = ans[i] * ProdL;
      ProdL = ProdL * nums[i];
    }
    return ans;
  }
}

