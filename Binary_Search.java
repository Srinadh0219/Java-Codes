import java.util.*;

public class Binary_Search {
    public static void main(String args[]) {
        int a[] = {7, 2, 5, 1, 8, 3};
        Scanner sc = new Scanner(System.in);

        // take key as input
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        // sort the array (binary search requires sorted array)
        Arrays.sort(a);

        int l = 0;
        int r = a.length - 1;  // correct: use array length
        boolean found = false;

        while (l <= r) {
            int mid = (l + r) / 2;

            if (a[mid] == key) {
                System.out.println("Element found at index " + mid);
                found = true;
                break;
            } else if (a[mid] < key) {
                l = mid + 1; // search right half
            } else {
                r = mid - 1; // search left half
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
