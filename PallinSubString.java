import java.util.*;
public class PallinSubString {
  public static void main(String args[]){
    String s = "ababd";
    boolean found = false;
    for (int i = 0; i < s.length()+1; i++) {
      for(int j=i+1;j<s.length()+1;j++){
      String temp = "";
      temp = s.substring(i, j);
      int left = 0;
      int right = temp.length() - 1;
      boolean isPallindrome = true;

      while (left < right) {
        if (temp.charAt(left) != temp.charAt(right)) {
          isPallindrome = false;
          break;
        }
        left++;
        right--;
         if (isPallindrome) {
           System.out.println(temp);
           found = true;
          break;
        }
      }
     
      if (found) {
        break;
    }
     }
    }
  }
}
