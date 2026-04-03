// Time Complexity :: O(nlogn)
// Worst case when array in ascending order ( arr[]={1,2,3,4,5} then sort it) then :: o(n^2)
public class Quick {

  public static void Print(int arr[]) {
      for (int i = 0; i < arr.length; i++) {
          System.out.println(arr[i]);
      }
  }

  public static void QuickSort(int arr[], int si, int ei) {
      if (si >= ei) {
          return;
      }
      int pdx = Partition(arr, si, ei);
      QuickSort(arr, si, pdx - 1);
      QuickSort(arr, pdx + 1, ei);
  }

  public static int Partition(int arr[], int si, int ei) {
      int pivot = arr[ei];
      int i = si - 1;

      for (int j = si; j < ei; j++) {
          if (arr[j] <= pivot) {
              i++;
              int temp = arr[i];
              arr[i] = arr[j];
              arr[j] = temp;
          }
      }

      // Swap pivot to correct position
      int temp = arr[i + 1];
      arr[i + 1] = arr[ei];
      arr[ei] = temp;

      return i + 1;
  }

  public static void main(String a[]) {
      int arr[] = {6, 3, 9, 5, 2, 8};
      QuickSort(arr, 0, arr.length - 1);
      Print(arr);
  }
}
