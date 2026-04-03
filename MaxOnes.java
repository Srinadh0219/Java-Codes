import java.util.*;
public class MaxOnes {
  public static void main(String args[]) {
    int a[] = { 1, 1, 0, 1,1,1,1,0, 1, 1, 1 ,0,0,0,1,1,1,1,1,1,};
    int max = Integer.MIN_VALUE;
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i] == 1) {
        count++;
      }
      if (a[i] != 1) {
        count = 0;
      }
      max = Math.max(max, count);

    }
    System.out.println(max);

  }
}
