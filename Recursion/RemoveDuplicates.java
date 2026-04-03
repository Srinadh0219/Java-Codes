 public class RemoveDuplicates {
  public static String removeDuplicates(String str) {
      String result = "";  // Store final string

      for (int i = 0; i < str.length(); i++) {
          char currentChar = str.charAt(i);

          // Check if character is already in result
          if (result.indexOf(currentChar) == -1) {
              result += currentChar;
          }
      }

      return result;
  }

  public static void main(String[] args) {
      String input = "programming";
      String output = removeDuplicates(input);

      System.out.println("Original String: " + input);
      System.out.println("String without duplicates: " + output);
  }
}

  

