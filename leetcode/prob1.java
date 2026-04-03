// convert IP -1.1.1.1 into 1[.]1[.]1[.]1


import java.util.*;
public class prob1 {
public static String Solve(String str){
  String ans="";
  for(int i=0;i< str.length();i++){
    char ch =str.charAt(i);
    if(ch=='.'){
  ans=ans+"[.]";
    }
    else{
      ans=ans+ch;
    }
  }
  return ans;}



  public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter IP address ");
    String str=sc.nextLine();
  String res = Solve(str);
  System.out.println("changed IP"+ res);
  }
}
