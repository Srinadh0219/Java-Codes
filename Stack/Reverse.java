import java.util.*;

public class Reverse {
  public static void main(String args[]) {
    String name = "Srinadh";

    Stack<Character> st = new Stack<>();

    for (int  i = 0; i < name.length(); i++) {
      st.push(name.charAt(i));
    }
    String s = "";

    while (!st.isEmpty()) { // until stack empty it will loop 
      s += st.pop();
    }
    System.out.println(s.toString());
  }
}