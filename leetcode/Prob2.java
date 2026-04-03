// jewels = 'aAAbb'  stones ='aA' then matched count of stones in jewels is 3




import java.util.*;

public class Prob2 {
  public static int Solve(String jew , String s){
    int cnt=0;
  
    
    char[] ch1=s.toCharArray();
   char[] ch2=jew.toCharArray();

    for(int i=0;i<ch1.length;i++){
        char temp=ch1[i];
        for(int j=0;j<ch2.length;j++){
          if(temp==ch2[j]){
            cnt=cnt+1;
          }
        }
    }
    
  return cnt;
  }


  public static void main(String args[]){
     
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter String of jewels");
    String jewels=sc.nextLine();
    System.out.println("Enter String of Stones");
    String stones=sc.nextLine();
   int result =Solve(jewels , stones);
    System.out.println("matched stones in jewels : "+ result);
  }
}
