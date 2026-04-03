// i/p: s={"apple banana hot bot cat bat"}
// o/p:banana,bot,bat


import java.util.*;

public class Split {
  public static void main(String args[]){
    String str = "apple banana hot bot cat bat";
    String[] s = str.split(" "); 
  
    int index=0;
    for(int i=0;i<s.length;i++){
      if(s[i].charAt(0)=='b'){
        s[index]=s[i];
        index++;
      }
    } 
    for (int i = 0; i < index; i++) {
      System.out.println(s[i]);
  }
  }
}
