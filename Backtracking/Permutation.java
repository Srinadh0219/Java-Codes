public class Permutation {
  public static void findPermutation(String str , String ans) {
      // Base condition: when string is empty, print permutation
      if (str.length() == 0) {
          System.out.println(ans);
          return;
      }

      // Choose each character and recursively find permutations
      for (int i = 0; i < str.length(); i++) {
          char curr = str.charAt(i);
          String Newstr = str.substring(0, i) + str.substring(i + 1); // here i + 1 to n - 1 
          findPermutation(Newstr, ans + curr);
      }
  }

  public static void main(String args[]) {
      String str = "abc";
      String ans = "";
      findPermutation(str, ans);
  }
}

