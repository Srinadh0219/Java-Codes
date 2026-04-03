public class Strong {
  
  public static int  Recurse(int sum , int n){
     if(n==0){
      sum+=1;
     }
     else{
      sum+=n*(n-1);
     }
     return sum;
  }
    public static void main(String[] args) {
        int num = 145;
  
        // convert to string
        String s = String.valueOf(num);
  
        // length of number
       
     int sum=0;
     int ans=0;
        // traverse each digit
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);        // get each character
            int digit = c - '0';         // convert char to int
             
            int result= Recurse(sum,digit);
          
            ans=ans+result;
        }
          if(ans==num){
            System.out.println("It is Strong number");
          }
          else{
            System.out.println("Not a Strong num");
          }
        }
     
    }
  
  

