import java.util.*;

public class PascalTraining {

  public static void main(String args[]) {

    ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
    ArrayList<Integer> temp1 = new ArrayList<>();
    temp1.add(1);
    ans.add(temp1);
    int val = 0;
    for (int i = 1; i < 5; i++) {
      ArrayList<Integer> temp2 = new ArrayList<>();
      temp2.add(1);
      for (int j = 1; j < i; j++) {
        val = ans.get(i - 1).get(j) + ans.get(i - 1).get(j - 1);
        temp2.add(val);
      }
      temp2.add(1);
      ans.add(temp2);
    }
    System.out.println(ans);
  }
}
