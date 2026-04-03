import java.util.*;
public class problem5 {
  public static void main(String[] args){
    HashMap<Character , Integer> map = new HashMap<>();   
    String s="aAAabb";
    
    for(int i=0;i<s.length();i++){
     char ch=s.charAt(i);
    map.put(ch,map.getOrDefault(ch,0)+1);
  }

  String h="aA";
  int ans=0;
  for(int i=0;i<h.length();i++){
    char ch=h.charAt(i);
    if(map.containsKey(ch)){
      ans=ans+map.get(ch);
    }
  }
  System.out.println(ans);
}
}
