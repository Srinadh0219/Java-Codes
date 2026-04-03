public class RemoveDuplicate {
  public static String Duplicate(String s){
    String result=" ";
   
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (result.indexOf(c) == -1) {
          result += c;
      }
  }

  return result;
  }
  public static void main(String args[]){
    System.out.println(Duplicate("Bananas"));
  }
}
