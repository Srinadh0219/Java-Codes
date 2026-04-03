// COUNT THE THE NUMBER OF DIGITS FREQUENCY

import java.util.*;

public class problem1 {
  public static void main(String a[]){
    HashMap <Integer , Integer > map= new HashMap<>();

   int[] arr ={1,5,8,0,1,8,1,5,1};
   
    for(int i=0;i<arr.length;i++){
      int n =arr[i];

      if(map.containsKey(n)){

        int val = map.get(n);
        map.put(n,val+1);

           }

      else{

        map.put(n,1);

      }
    }
    for(int print :  map.keySet()){
      System.out.println(print +" -> "+ map.get(print));
    }
  }
}
