import java.util.*;
// CHaracter Frequency in a string
public class problem2 {
  public static void main(String a[]){
    HashMap <Character , Integer > map =new HashMap<>();
    String str = "hello";
    
    for(char c : str.toCharArray() ){  // convert String to Char
      if(map.containsKey(c)){
       int val =map.get(c);
       map.put(c,val+1);
      }
      else{
        map.put(c,1);
      }
    }
    for(char sri: map.keySet()){
      System.out.println(sri +" "+ map.get(sri));
    }
  }
}
