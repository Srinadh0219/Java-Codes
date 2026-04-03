public class Armstrong {
  public static void main(String[] args) {
      int num = 153;

      // convert to string
      String s = String.valueOf(num);

      // length of number
     
   int sum=0;
      // traverse each digit
      for (int i = 0; i < s.length(); i++) {
          char c = s.charAt(i);        // get each character
          int digit = c - '0';         // convert char to int
         sum+=digit*digit*digit;       
          
      }
    if(num == sum){
      System.out.println("It is Armstrong" );
    }
    else{
      System.out.println("It is  not a Armstrong" );
    }
  }
}
