import java.util.*;

public class StartEnd_Sorted {
  public static void main(String args[]){
 

    int start[] = {1, 3, 0, 5, 8, 5};   // DSA->Greedy Algorithm->2nd video
    int end[] = { 2, 4, 6, 7, 9, 9 }; // e[] should be in sorted array -important
    
    int maxActivity = 0;
       ArrayList<Integer> ans = new ArrayList<>();
    ans.add(0);
    int lastEnd = end[0];
    maxActivity = 1;
    for (int i = 1; i < end.length; i++) {
      if (start[i] >= lastEnd) {
        maxActivity++;
        lastEnd = end[i];
        ans.add(i);
      }
    }
    System.out.println("maximum number of activites are : " + maxActivity);

    for (int i = 0; i < ans.size(); i++) {
      System.out.print("A"+ans.get(i)+" ");
    }
    System.err.println();
  }
}
