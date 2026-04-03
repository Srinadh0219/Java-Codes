// MAximum SubString of length 3 with Distinct elements 
// BruteForce approach time complexity is O(n3) 
// s.substring time complexity is O(n) (where k and S values are high) and its function fun() have O(n)


import java.util.*;

public  class SubString_count {

  public static boolean fun(String s, int k) {
    HashSet<Character> ch = new HashSet<>();
    for (int i = 0; i < k; i++) {
      ch.add(s.charAt(i));
    }
    if (ch.size() == k) {
      return true;
    } else
      return false;
  }
  
  public static void main(String args[]) {
    String s = "aababcabc";
    int n=s.length();
    int ans=0;
    int k=3;
    String res="";

    for(int i=0;i<=n-k;i++){
   boolean temp= fun(s.substring(i,i+k),k);
  
    if(temp){
      ans++;
    }
  
  }
  System.out.println(ans);
}
}