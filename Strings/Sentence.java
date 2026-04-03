import java.util.*;

public class Sentence {

  public static int Highest(String words[]){
   int n= words.length;
   int val=0;
     for(int i=0;i<n;i++){
        int ans=1;
        String s=words[i];
        for(int j=0;j<s.length();j++){
          if(s.charAt(j)==' '){
            ans++;
          }
        }
        val=Math.max(ans,val);
     
     }   
     return val;
  }
  public static void main(String args[]){
  String words[] = {"Thank you all","But they solve problems" ,"Sri and Ram like leetcode"};
  System.out.println(  Highest(words));
  }
}
 