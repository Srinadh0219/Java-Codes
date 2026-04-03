import java.util.*;

public class Max_SubArray {
  public static void main(String args[]) {
    int arr[] = { 5, 9, 1, 8, 7 };
    int j = 0;
    int i = 0;
    int k = 3;
    int size = arr.length;
    int sum = 0;
    int max = Integer.MIN_VALUE;

    while (j < size) {

      sum = sum + arr[j];
      if (j - i + 1 < k) {
        j++;
      }

      else if (j - i + 1 == k) {
        max = Math.max(max, sum);
        sum = sum - arr[j];
        i++;
        j++;
      }

    }

    System.out.println(max);
  }
}
