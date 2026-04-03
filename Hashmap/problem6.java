// Decoding Problem --> it will decode the meassage as the alphabetical order 
//  bad boy = (abc de) then abo=bad


import java.util.*;

public class problem6 {
  public static void main(String[] args){
    HashMap < Character , Character > map = new HashMap<>();
    String Key="bad boy is bat bot";  // Here Key will converted into alphabetical text
    int temp = 97;
    for(int i=0;i<Key.length();i++){
      char ch=Key.charAt(i);
       if(ch!=' ' && !map.containsKey(ch)){
       map.put(ch,(char)temp);
       temp++;
       }
    }

    String ans="";
    String message ="boy";
    for(int i=0;i<message.length();i++){
     char c = message.charAt(i);
     System.out.println(c);
     if(c!=' '){
     char val= map.get(c);
     ans+=val;
    }
     else
     {
      ans+=' ';
     }
    }
    System.out.println(ans);
  } 
}
