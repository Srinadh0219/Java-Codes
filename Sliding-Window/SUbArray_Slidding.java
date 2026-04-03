// Maximum SubArray of length of three elements

public class SUbArray_Slidding {
  public static void main(String args[]) {
    int a[] = { 2, 3, 6, 8, 4, 5, 6 };
    int n = a.length;
    int l = 0;
    int ans = 0;
    int temp = 0;

    for (int r = 0; r < n; r++) {
      temp += a[r];

      if (r - l == 3) {
        temp -= a[l];
        l++;
      }
      if (r - l + 1 == 3) {
        ans = Math.max(ans, temp);
      }
    }
    System.out.println("Maximum SubArray of length of three elements is : " + ans);
  }
}
