import java.util.*;

public class problem {
    public static void main(String args[]) {
        int a[] = {1, 2, 2, 4};
        int duplicate = -1; // initialize
        int missing = -1;   // initialize
        HashSet<Integer> hs = new HashSet<>();

        for (int i = 0; i < a.length; i++) {
            int val = a[i];
            if (hs.contains(val)) {
                duplicate = val; // found duplicate
            } else {
                hs.add(val);
            }
        }

        for (int i = 1; i <= a.length; i++) {
            if (!hs.contains(i)) {
                missing = i; // found missing
            }
        }

        System.out.println("Duplicate: " + duplicate + ", Missing: " + missing);
    }
}
