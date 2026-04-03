import java.util.*;

 // same number will pair then how many pairs will there in an array

public class problem4 {
  public static void main(String arr[]){
    HashMap <Integer , Integer> map = new HashMap<>();
    int a[]={1,2,1,2,1};
    int ans=0;
    for(int i=0;i<a.length;i++){
    if(map.containsKey(a[i])){
      ans=ans + map.get(a[i]);
      map.put(a[i],map.get(a[i])+1);
     
    }
    else{
      map.put(a[i],1);
    }
    }

System.out.println(ans);
  }
}
