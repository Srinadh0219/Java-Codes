//Smallest Element by Kth place
import java.util.*;
public class Smallest {
  public static void main(String args[]){
  int[] temp = {7, 10, 4, 3, 20, 15};
int k = 3;
Arrays.sort(temp);
System.out.println("Kth Smallest: " + temp[k - 1]);

}
}