import java.util.*;

public class Main {
  public static void main(String args[]){
    // We can use List in place of ArrayList
  ArrayList<ArrayList<Integer>> arr =new ArrayList<>(); // 2D array List

  ArrayList<Integer> temp=new ArrayList<>();   // 1D array list 
  temp.add(2);
  temp.add(3);
  arr.add(temp);

  ArrayList<Integer> temp1=new ArrayList<>();
  temp1.add(4);
  temp1.add(5);
  arr.add(temp1);
  System.out.println(arr);


}
}
