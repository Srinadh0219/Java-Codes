import java.util.*;

public class Pairs {
  public static void main(String args[]){
    String pair[]={
      "ca","ad","ac","da","zz"
    };
    HashMap<String , Integer> map=new HashMap<>();
      int ans=0;
    for(int i=0;i<pair.length;i++){
      if(map.containsKey(pair[i])){
        
        int val = map.get(pair[i]);

        map.put(pair[i],val+1);
      }
      else{
        map.put(pair[i],1);
      }
    }
   
  }
}
