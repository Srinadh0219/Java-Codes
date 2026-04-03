import java.util.*;

public class StartEnd_Unsorted {
  public static void main(String args[]) {

    int start[] = { 1, 3, 0, 5, 8, 5 }; 
    int end[] = { 2, 4, 6, 7, 9, 9 }; 
    int maxActivity = 0;
   
    ArrayList<Integer> ans = new ArrayList<>();

    // if unsorted array given in end array then we do like this
 
    int activites[][] = new int[start.length][3]; // 3 columns 1-index , 2-start , 3-end
    for (int i = 0; i < start.length; i++) {
      activites[i][0] = i;
      activites[i][1] = start[i];
      activites[i][2] = end[i];

    }
    // lamda function
    Arrays.sort(activites, Comparator.comparingDouble(o -> o[2])); // it will sort end array and adjust the start array and end array by end array sorted

    ans.add(activites[0][0]);
    int lastEnd = activites[0][2];
    maxActivity = 1;
    for (int i = 1; i < end.length; i++) {
      if (activites[i][1] >= lastEnd) {
        maxActivity++;
        lastEnd = activites[i][2];
        ans.add(activites[i][0]);
      }
    }
    System.out.println("maximum number of activites are : " + maxActivity);

    for (int i = 0; i < ans.size(); i++) {
      System.out.print("A" + ans.get(i) + " ");
    }
    System.out.println();
  }
}
