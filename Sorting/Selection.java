public class Selection {

  public static void Sort(int a[]) {
    int n = a.length;
    for (int i = 0; i < n - 1; i++) {
      int minIndex = i;
      for (int j = i + 1; j < n; j++) {
        if (a[j] < a[minIndex]) {
          minIndex = j;
        }
      }
      // Swap a[i] with a[minIndex]
      int temp = a[i];
      a[i] = a[minIndex];
      a[minIndex] = temp;
    }

    // Print sorted array
    for (int i = 0; i < n; i++) {
      System.out.println(a[i]);
    }
  }

  public static void main(String args[]) {
    int a[] = {4, 2, 8, 1};
    Sort(a);
  }
}
