// MAximum SubString of length 3 with Distinct elements 
// time complexity is O(n) 



import java.util.*;

public class SubString_Sliding {
  public static void main(String args[]){
    String s="aababcabc";
    int l=0;
    int k=3;
   int n=s.length();
   int ans=0;
   HashMap<Character, Integer> map = new HashMap<>();
   
    for(int r=0;r<n;r++){
      
      char ch=s.charAt(r);
        
          map.put(ch,map.getOrDefault(ch,0)+1);
        
        if(r-l==3){
          char tch=s.charAt(l);  //  if the element is again came then we increment the value so now here when r-1==3 then we decrement it upto 0 then we delete it
           map.put(tch,map.get(tch)-1);
           if(map.get(tch)==0){
            map.remove(tch);
           }
           l++;
        }
        if(map.size()==k){
          ans++;
        }
    }
    System.out.println(ans);
  }
}
