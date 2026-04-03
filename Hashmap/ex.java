import java .util.*;


public class ex {
  public static void main(String a[]){
    // Creating HashMap
    HashMap < Integer , Integer> map = new HashMap<>();
    map.put(3,5);
    map.put(4,8);
    map.put(3,6);
    
    System.out.println(map.get(3));

    if(map.containsKey(3)){
      System.out.println("Your Present");
    }

    for(int sri:map.keySet()){
      System.out.println(sri +" "+ map.get(sri));
    }

  }
}
