//Maximum sub array length where subarray of length = 3

import java.util.*;

public class MaxSubArray {
  public static void main(String args[]) {
    int a[] = { 5, 9, 1, 8, 7 }; // 18
    int n = a.length;
    int sl = 3;

    int ans = 0;
    for (int i = 0; i < n - sl + 1; i++) {
      int j = i + sl - 1;
      int temp = 0;
      for (int k = i; k <= j; k++) // Here we give starting value and ending value
      {
        temp += a[k];
      }
      ans = Math.max(temp, ans);
    }
    System.out.println(ans);
  }

}
